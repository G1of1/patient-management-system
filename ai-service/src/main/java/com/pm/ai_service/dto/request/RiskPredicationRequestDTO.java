package com.pm.ai_service.dto.request;

import java.util.List;
import java.util.UUID;

import jakarta.validation.constraints.NotBlank;

public class RiskPredicationRequestDTO {
    @NotBlank
    private UUID id;

    @NotBlank(message = "Patient's name cannot be blank.")
    private String patientName;

    @NotBlank(message = "Date of birth cannot be blank.")
    private String dateOfBirth;

    @NotBlank(message = "Conditions cannot be blank.")
    private List<String> conditions;     


    @NotBlank(message = "Medications cannot be blank.")
    private List<String> medications;

    @NotBlank(message = "Allergies cannot be blank.")
    private List<String> allergies;

    @NotBlank(message = "Recent vitals cannot be blank.")
    private String recentVitals;        
    
    @NotBlank(message = "Recent notes cannot be blank.")
    private String recentNotes;        

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public String getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(String dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public List<String> getConditions() {
        return conditions;
    }

    public void setConditions(List<String> conditions) {
        this.conditions = conditions;
    }

    public List<String> getMedications() {
        return medications;
    }

    public void setMedications(List<String> medications) {
        this.medications = medications;
    }

    public List<String> getAllergies() {
        return allergies;
    }

    public void setAllergies(List<String> allergies) {
        this.allergies = allergies;
    }

    public String getRecentVitals() {
        return recentVitals;
    }

    public void setRecentVitals(String recentVitals) {
        this.recentVitals = recentVitals;
    }

    public String getRecentNotes() {
        return recentNotes;
    }

    public void setRecentNotes(String recentNotes) {
        this.recentNotes = recentNotes;
    }

}
