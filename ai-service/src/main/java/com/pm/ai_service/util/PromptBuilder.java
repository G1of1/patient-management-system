package com.pm.ai_service.util;

import java.text.MessageFormat;
import java.util.List;

import org.springframework.stereotype.Component;


@Component
public class PromptBuilder {
    private String riskPredictionPrompt;
    private String explainRequestPrompt;
    private String dischargeSummaryPrompt;
    private String clinicalNotesPrompt;

    public String getRiskPredictionPrompt() {
        return riskPredictionPrompt;
    }

    public void setRiskPredictionPrompt(String patientName, 
        String dateOfBirth, List<String> conditions, List<String> medications, 
        List<String> allergies, String vitals, String notes) {
        this.riskPredictionPrompt = MessageFormat.format("""
                Return ONLY valid JSON. No explanations. No text outside JSON.
                JSON schema:
                ```json
                "risks": [
                "risk": "string",
                "reason": "string",
                "preventativeActions": ["string"]
                ]
                ```
                Patient Information:
                Patient Name: {0}
                DOB: {1}
                Conditions: {2}
                Medications: {3}
                Allergies: {4}
                Vitals: {5}
                Notes: {6}
        """, patientName, dateOfBirth, conditions, medications, allergies, vitals, notes);
    }

    public String getExplainRequestPrompt() {
        return explainRequestPrompt;
    }

    public void setExplainRequestPrompt(String audience, String text) {
        this.explainRequestPrompt = MessageFormat.format("""
                You are a medical explainer AI.
                Return ONLY valid JSON.
                
                ```json
                "explanation": "string"
                ```
                Audience: {0}
                Text: {1}

                """, audience, text);
    }

    public String getDischargeSummaryPrompt() {
        return dischargeSummaryPrompt;
    }

    public void setDischargeSummaryPrompt(String patientName, 
        String admissionReason, String treatmentGiven, String medications, 
        String followUp, String doctorNotes) {
        this.dischargeSummaryPrompt = MessageFormat.format("""
                You are a hospital discharge assistant.
                Return ONLY valid JSON.
                JSON schema:
                ```json
                "summary": "string",
                "medications": ["string"],
                "followUpInstructions": ["string"]
                ```
                Patient Information:
                Patient: {0}
                Admission Reason: {1}
                Treatment: {2}
                Medications: {3}
                Follow Up: {4}
                Notes: {5}
                """, patientName, admissionReason, treatmentGiven, medications, followUp, doctorNotes);
    }

    public String getClinicalNotesPrompt() {
        return clinicalNotesPrompt;
    }

    public void setClinicalNotesPrompt(String doctorName, String patientName, String rawNotes) {
        this.clinicalNotesPrompt = MessageFormat.format("""
                You are a clinical documentation assistant.
                Return ONLY valid JSON.
                ```json
                "subjective": "string",
                "objective": "string",
                "assessment": "string",
                "plan": "string"
                ```
                Information:
                Doctor: {0}
                Patient: {1}
                Raw Notes: {2}
                """, doctorName, patientName, rawNotes);
    }
    
}
