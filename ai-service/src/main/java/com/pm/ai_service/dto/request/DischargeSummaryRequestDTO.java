package com.pm.ai_service.dto.request;

import jakarta.validation.constraints.NotBlank;

public class DischargeSummaryRequestDTO {
    @NotBlank(message = "Patient's name cannot be blank.")
    private String patientName;

    @NotBlank(message = "Admission reason cannot be blank.")
    private String admissionReason;

    @NotBlank(message = "Treatment given cannot be blank.")
    private String treatmentGiven;

    @NotBlank(message = "Medications prescribed cannot be blank.")
    private String medicationsPrescribed;

    @NotBlank(message = "Follow-up instructions cannot be blank.")
    private String followUpInstructions;

    @NotBlank(message = "Doctor's notes cannot be blank.")
    private String doctorNotes;

    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public String getAdmissionReason() {
        return admissionReason;
    }

    public void setAdmissionReason(String admissionReason) {
        this.admissionReason = admissionReason;
    }

    public String getTreatmentGiven() {
        return treatmentGiven;
    }

    public void setTreatmentGiven(String treatmentGiven) {
        this.treatmentGiven = treatmentGiven;
    }

    public String getMedicationsPrescribed() {
        return medicationsPrescribed;
    }

    public void setMedicationsPrescribed(String medicationsPrescribed) {
        this.medicationsPrescribed = medicationsPrescribed;
    }

    public String getFollowUpInstructions() {
        return followUpInstructions;
    }

    public void setFollowUpInstructions(String followUpInstructions) {
        this.followUpInstructions = followUpInstructions;
    }

    public String getDoctorNotes() {
        return doctorNotes;
    }

    public void setDoctorNotes(String doctorNotes) {
        this.doctorNotes = doctorNotes;
    }

    

}
