package com.pm.patient_service.service;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.pm.patient_service.model.AuditLog;
import com.pm.patient_service.model.Patient;
import com.pm.patient_service.repository.AuditLogRepository;
import com.pm.patient_service.repository.PatientRepository;

@Service
public class AuditService {
    private final AuditLogRepository auditLogRepository;
    private final ObjectMapper objectMapper;
    private final PatientRepository patientRepository;

    public AuditService(AuditLogRepository auditLogRepository, ObjectMapper objectMapper, PatientRepository patientRepository) {
        this.auditLogRepository = auditLogRepository;
        this.objectMapper = objectMapper;
        this.patientRepository = patientRepository;
    }

    public AuditLog recordCreate(Patient after, String performedBy) {
        AuditLog log = new AuditLog();
        log.setPatientId(after.getId());
        log.setAction("CREATE");
        log.setPayloadBefore(null);
        log.setPayloadAfter(serialize(after));
        log.setTimestamp(Instant.now());
        log.setPerformedBy(performedBy);
        return auditLogRepository.save(log);
    }

    public AuditLog recordUpdate(Patient before, Patient after, String performedBy) {
        AuditLog log = new AuditLog();
        log.setPatientId(after.getId());
        log.setAction("UPDATE");
        log.setPayloadBefore(serialize(before));
        log.setPayloadAfter(serialize(after));
        log.setTimestamp(Instant.now());
        log.setPerformedBy(performedBy);
        return auditLogRepository.save(log);
    }

    public AuditLog recordDelete(Patient before, String performedBy) {
        AuditLog log = new AuditLog();
        log.setPatientId(before.getId());
        log.setAction("DELETE");
        log.setPayloadBefore(serialize(before));
        log.setPayloadAfter(null);
        log.setTimestamp(Instant.now());
        log.setPerformedBy(performedBy);
        return auditLogRepository.save(log);
    }

    public List<AuditLog> getHistory(UUID patientId) {
        return auditLogRepository.findByPatientIdOrderByTimestampDesc(patientId);
    }

    public Optional<AuditLog> findById(UUID id) {
        return auditLogRepository.findById(id);
    }

    public boolean rollbackTo(AuditLog entry, String performedBy) {
        if(entry == null || entry.getPayloadBefore() == null) return false;

        try {
            Patient previous = objectMapper.readValue(entry.getPayloadBefore(), Patient.class);
            // restore previous state
            patientRepository.save(previous);

            // record an audit entry representing the rollback
            AuditLog rollbackLog = new AuditLog();
            rollbackLog.setPatientId(previous.getId());
            rollbackLog.setAction("ROLLBACK");
            rollbackLog.setPayloadBefore(entry.getPayloadAfter());
            rollbackLog.setPayloadAfter(entry.getPayloadBefore());
            rollbackLog.setTimestamp(Instant.now());
            rollbackLog.setPerformedBy(performedBy);
            auditLogRepository.save(rollbackLog);
            return true;
        } catch (JsonProcessingException e) {
            return false;
        }
    }

    private String serialize(Patient p) {
        try {
            return objectMapper.writeValueAsString(p);
        } catch (JsonProcessingException e) {
            return null;
        }
    }
}
