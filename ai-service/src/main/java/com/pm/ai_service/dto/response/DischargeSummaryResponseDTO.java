package com.pm.ai_service.dto.response;

import java.util.List;

public class DischargeSummaryResponseDTO {
    private String summary;
    private List<String> medications;
    private List<String> followUpInstructions;


    public void setSummary(String summary) {
        this.summary = summary;
    }

    public String getSummary() {
        return summary;
    }

    public void setMedications(List<String> medications) {
        this.medications = medications;
    }

    public List<String> getMedications() {
        return medications;
    }

    public void setFollowUpInstructions(List<String> followUpInstructions) {
        this.followUpInstructions = followUpInstructions;
    }

    public List<String> getFollowUpInstructions() {
        return followUpInstructions;
    }
}
