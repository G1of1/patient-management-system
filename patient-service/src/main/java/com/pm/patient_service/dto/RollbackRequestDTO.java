package com.pm.patient_service.dto;

import java.util.UUID;

public class RollbackRequestDTO {
    private UUID auditId;
    private String performedBy;

    public UUID getAuditId() { return auditId; }
    public void setAuditId(UUID auditId) { this.auditId = auditId; }
    public String getPerformedBy() { return performedBy; }
    public void setPerformedBy(String performedBy) { this.performedBy = performedBy; }
}
