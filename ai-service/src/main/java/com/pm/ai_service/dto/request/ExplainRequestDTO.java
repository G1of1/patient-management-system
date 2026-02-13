package com.pm.ai_service.dto.request;

import jakarta.validation.constraints.NotBlank;

public class ExplainRequestDTO {
    @NotBlank
    private String medicalText;

    @NotBlank
    private String targetAudience;
    public String getMedicalText() {
        return medicalText;
    }

    public void setMedicalText(String medicalText) {
        this.medicalText = medicalText;
    }

    public String getTargetAudience() {
        return targetAudience;
    }

    public void setTargetAudience(String targetAudience) {
        this.targetAudience = targetAudience;
    }
}
