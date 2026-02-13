package com.pm.patient_service.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.stereotype.Service;

import com.pm.patient_service.dto.AuditEntryDTO;
import com.pm.patient_service.dto.PaginatedResponseDTO;
import com.pm.patient_service.dto.PatientRequestDTO;
import com.pm.patient_service.dto.PatientResponseDTO;
import com.pm.patient_service.dto.PatientSearchCriteriaDTO;
import com.pm.patient_service.exception.EmailAlreadyExistsException;
import com.pm.patient_service.exception.PatientNotFoundException;
import com.pm.patient_service.grpc.BillingServiceGrpcClient;
import com.pm.patient_service.kafka.KafkaProducer;
import com.pm.patient_service.mapper.PatientMapper;
import com.pm.patient_service.model.AuditLog;
import com.pm.patient_service.model.Patient;
import com.pm.patient_service.repository.PatientRepository;
import com.pm.patient_service.repository.PatientSpecification;

@Service
public class PatientService {
    private final PatientRepository patientRepository;
    private final BillingServiceGrpcClient billingServiceGrpcClient;
    private final KafkaProducer kafkaProducer;
    private final AuditService auditService;



    public PatientService(PatientRepository patientRepository, BillingServiceGrpcClient billingServiceGrpcClient, KafkaProducer kafkaProducer, AuditService auditService) {
        this.patientRepository = patientRepository;
        this.billingServiceGrpcClient = billingServiceGrpcClient;
        this.kafkaProducer = kafkaProducer;
        this.auditService = auditService;
    }

    public List<PatientResponseDTO> getPatients() {
        List<Patient> patients = patientRepository.findAll();
        return patients.stream().map(patient -> PatientMapper.toDTO(patient)).toList();
    }

    /**
     * Search patients based on multiple criteria with pagination and sorting.
     * @param criteria The search criteria (name, email, address, date ranges, pagination)
     * @return Paginated response containing matching patients
     */
    public PaginatedResponseDTO<PatientResponseDTO> searchPatients(PatientSearchCriteriaDTO criteria) {
        // Build sort order
        Sort.Direction direction = "asc".equalsIgnoreCase(criteria.getSortOrder()) 
            ? Sort.Direction.ASC 
            : Sort.Direction.DESC;
        Sort sort = Sort.by(direction, criteria.getSortBy());

        // Create pageable
        Pageable pageable = PageRequest.of(criteria.getPage(), criteria.getPageSize(), sort);

        // Execute search using specification
        Page<Patient> page = patientRepository.findAll(
            PatientSpecification.searchByMultipleCriteria(criteria),
            pageable
        );

        // Convert to DTOs
        List<PatientResponseDTO> content = page.getContent()
            .stream()
            .map(PatientMapper::toDTO)
            .toList();

        // Build paginated response
        return new PaginatedResponseDTO<>(
            content,
            criteria.getPage(),
            criteria.getPageSize(),
            page.getTotalElements(),
            page.getTotalPages()
        );
    }

    public PatientResponseDTO createPatient(PatientRequestDTO patientRequestDTO) {
        if(patientRepository.existsByEmail(patientRequestDTO.getEmail())) {
            throw new EmailAlreadyExistsException("A patient with this email already exists.");
        }
        Patient model = PatientMapper.toModel(patientRequestDTO);
        Patient newPatient = patientRepository.save(model);

        //Creating billing account for new patient
        billingServiceGrpcClient.createBillingAccount(newPatient.getId().toString(), newPatient.getName(), newPatient.getEmail());

        kafkaProducer.sendEvent(newPatient);

        // Record audit
        auditService.recordCreate(newPatient, null);

        return PatientMapper.toDTO(newPatient);
    }

    public PatientResponseDTO updatePatient(UUID id, PatientRequestDTO patientRequestDTO) {
        Patient patient = patientRepository.findById(id).orElseThrow(() -> new PatientNotFoundException("Patient not found with ID: " + id));
        if(patientRepository.existsByEmailAndIdNot(patientRequestDTO.getEmail(), id)) {
            throw new EmailAlreadyExistsException("A patient with this email already exists.");
        }
        // Keep a copy for audit before changes
        Patient before = new Patient();
        before.setId(patient.getId());
        before.setName(patient.getName());
        before.setEmail(patient.getEmail());
        before.setAddress(patient.getAddress());
        before.setDateOfBirth(patient.getDateOfBirth());
        before.setRegisteredDate(patient.getRegisteredDate());

        patient.setName(patientRequestDTO.getName());
        patient.setEmail(patientRequestDTO.getEmail());
        patient.setAddress(patientRequestDTO.getAddress());
        patient.setDateOfBirth(LocalDate.parse(patientRequestDTO.getDateofBirth()));

        Patient updatedPatient = patientRepository.save(patient);

        // Record audit
        auditService.recordUpdate(before, updatedPatient, null);

        return PatientMapper.toDTO(updatedPatient);
    }
    
    public void deletePatient(UUID id) {
        Patient before = patientRepository.findById(id).orElse(null);
        if(before != null) {
            auditService.recordDelete(before, null);
        }
        patientRepository.deleteById(id);
    }

    public List<AuditEntryDTO> getPatientHistory(UUID patientId) {
        List<AuditLog> logs = auditService.getHistory(patientId);
        return logs.stream().map(log -> {
            AuditEntryDTO dto = new AuditEntryDTO();
            dto.setId(log.getId());
            dto.setPatientId(log.getPatientId());
            dto.setAction(log.getAction());
            dto.setPayloadBefore(log.getPayloadBefore());
            dto.setPayloadAfter(log.getPayloadAfter());
            dto.setTimestamp(log.getTimestamp());
            dto.setPerformedBy(log.getPerformedBy());
            return dto;
        }).collect(Collectors.toList());
    }

    public boolean rollbackPatient(UUID patientId, UUID auditId, String performedBy) {
        Optional<AuditLog> entryOpt = auditService.findById(auditId);
        if(entryOpt.isEmpty()) return false;
        AuditLog entry = entryOpt.get();
        if(!entry.getPatientId().equals(patientId)) return false;
        return auditService.rollbackTo(entry, performedBy);
    }

    public boolean isPatientAssignedToDoctor(UUID patientId, UUID doctorId) {
        return patientRepository
                .existsByIdAndAssignedDoctorId(patientId, doctorId);
    }

    public boolean isPatientOwner(UUID patientId, UUID userId) {
        return patientRepository
                .existsByIdAndUserId(patientId, userId);
    }

    public boolean isPatientInNurseDepartment(UUID patientId, Authentication auth) {
        JwtAuthenticationToken jwt = (JwtAuthenticationToken) auth;
        String nurseDepartment = (String) jwt.getTokenAttributes().get("department");

        return patientRepository
                .existsByIdAndDepartment(patientId, nurseDepartment);
    }
}
