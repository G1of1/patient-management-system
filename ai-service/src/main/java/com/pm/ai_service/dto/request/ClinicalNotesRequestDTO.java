package com.pm.ai_service.dto.request;

import jakarta.validation.constraints.NotBlank;

public class ClinicalNotesRequestDTO {
    
    @NotBlank(message = "Notes cannot be blank.")
    private String rawNotes;     // Doctor's messy notes

    @NotBlank(message = "Doctor's name cannot be blank.")
    private String doctorName;

    @NotBlank(message = "Patient's name cannot be blank.")
    private String patientName;

    public String getRawNotes() {
        return rawNotes;
    }

    public void setRawNotes(String rawNotes) {
        this.rawNotes = rawNotes;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public void setDoctorName(String doctorName) {
        this.doctorName = doctorName;
    }

    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    
}
