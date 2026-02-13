package com.pm.patient_service.controller;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.pm.patient_service.dto.PatientRequestDTO;
import com.pm.patient_service.dto.PatientResponseDTO;
import com.pm.patient_service.dto.AuditEntryDTO;
import com.pm.patient_service.dto.RollbackRequestDTO;
import com.pm.patient_service.dto.PatientSearchCriteriaDTO;
import com.pm.patient_service.dto.PaginatedResponseDTO;
import com.pm.patient_service.dto.validators.CreatePatientValidationGroup;
import com.pm.patient_service.service.PatientService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.groups.Default;


@RestController
@RequestMapping("/patients")
@Tag(name = "Patient", description = "API for managing patients.")
public class PatientController {
    private final PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }
    
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping()
    @Operation(summary = "Get all patients.")
    public ResponseEntity<List<PatientResponseDTO>> getPatients() {
        List<PatientResponseDTO> patients = patientService.getPatients();
        return ResponseEntity.ok().body(patients);
    }

    @PreAuthorize("hasRole('ADMIN', 'DOCTOR', 'NURSE')")
    @GetMapping("/search")
    @Operation(summary = "Search patients with filters and pagination.")
    public ResponseEntity<PaginatedResponseDTO<PatientResponseDTO>> searchPatients(
            @Parameter(description = "Patient name (partial match, case-insensitive)")
            @RequestParam(required = false) String name,
            
            @Parameter(description = "Patient email (partial match, case-insensitive)")
            @RequestParam(required = false) String email,
            
            @Parameter(description = "Patient address (partial match, case-insensitive)")
            @RequestParam(required = false) String address,
            
            @Parameter(description = "Date of birth from (YYYY-MM-DD)")
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateOfBirthFrom,
            
            @Parameter(description = "Date of birth to (YYYY-MM-DD)")
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateOfBirthTo,
            
            @Parameter(description = "Registered date from (YYYY-MM-DD)")
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate registeredDateFrom,
            
            @Parameter(description = "Registered date to (YYYY-MM-DD)")
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate registeredDateTo,
            
            @Parameter(description = "Page number (0-indexed)")
            @RequestParam(defaultValue = "0") Integer page,
            
            @Parameter(description = "Page size")
            @RequestParam(defaultValue = "20") Integer pageSize,
            
            @Parameter(description = "Sort by field (name, email, registeredDate, dateOfBirth)")
            @RequestParam(defaultValue = "registeredDate") String sortBy,
            
            @Parameter(description = "Sort order (asc or desc)")
            @RequestParam(defaultValue = "desc") String sortOrder) {
        
        PatientSearchCriteriaDTO criteria = new PatientSearchCriteriaDTO();
        criteria.setName(name);
        criteria.setEmail(email);
        criteria.setAddress(address);
        criteria.setDateOfBirthFrom(dateOfBirthFrom);
        criteria.setDateOfBirthTo(dateOfBirthTo);
        criteria.setRegisteredDateFrom(registeredDateFrom);
        criteria.setRegisteredDateTo(registeredDateTo);
        criteria.setPage(page);
        criteria.setPageSize(pageSize);
        criteria.setSortBy(sortBy);
        criteria.setSortOrder(sortOrder);
        
        PaginatedResponseDTO<PatientResponseDTO> result = patientService.searchPatients(criteria);
        return ResponseEntity.ok().body(result);
    }
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping()
    @Operation(summary = "Create a patient.")
    public ResponseEntity<PatientResponseDTO> createPatient(@Validated({Default.class, CreatePatientValidationGroup.class}) @RequestBody PatientRequestDTO patientRequestDTO) {
        PatientResponseDTO patientResponseDTO = patientService.createPatient(patientRequestDTO);
        return ResponseEntity.ok().body(patientResponseDTO);
    }
    
    @PreAuthorize("@patientSecurity.canAccessPatient(#id, authentication)")
    @PutMapping("/{id}")
    @Operation(summary = "Update a patient.")
    public ResponseEntity<PatientResponseDTO> updatePatient(@PathVariable UUID id, @Validated({Default.class}) @RequestBody PatientRequestDTO patientRequestDTO) {
        PatientResponseDTO patientResponseDTO = patientService.updatePatient(id, patientRequestDTO);
        return ResponseEntity.ok().body(patientResponseDTO);
    }


    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a patient.")
    public ResponseEntity<Void> deletePatient(@PathVariable UUID id) {
        patientService.deletePatient(id);
        return ResponseEntity.noContent().build();
    }

    @PreAuthorize("@patientSecurity.canAccessPatient(#id, authentication)")
    @GetMapping("/{id}/history")
    @Operation(summary = "Get audit/change history for a patient.")
    public ResponseEntity<List<AuditEntryDTO>> getPatientHistory(@PathVariable UUID id) {
        List<AuditEntryDTO> history = patientService.getPatientHistory(id);
        return ResponseEntity.ok(history);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/{id}/rollback")
    @Operation(summary = "Rollback patient record to a previous audit entry (admin only).")
    public ResponseEntity<Void> rollbackPatient(@PathVariable UUID id, @RequestBody RollbackRequestDTO request) {
        boolean ok = patientService.rollbackPatient(id, request.getAuditId(), request.getPerformedBy());
        if(ok) return ResponseEntity.ok().build();
        return ResponseEntity.badRequest().build();
    }
    
    
}
