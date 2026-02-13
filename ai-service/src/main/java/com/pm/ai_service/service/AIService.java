package com.pm.ai_service.service;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;
import com.pm.ai_service.dto.request.ClinicalNotesRequestDTO;
import com.pm.ai_service.dto.request.DischargeSummaryRequestDTO;
import com.pm.ai_service.dto.request.ExplainRequestDTO;
import com.pm.ai_service.dto.request.RiskPredicationRequestDTO;
import com.pm.ai_service.dto.response.ClinicalNotesResponseDTO;
import com.pm.ai_service.dto.response.DischargeSummaryResponseDTO;
import com.pm.ai_service.dto.response.ExplainResponseDTO;
import com.pm.ai_service.dto.response.RiskPredictionResponseDTO;
import com.pm.ai_service.util.AIResponseParser;
import com.pm.ai_service.util.PromptBuilder;


@Service
public class AIService {

    private final Client client;
    private final PromptBuilder promptBuilder;
    private final AIResponseParser parser;
    public AIService(
            PromptBuilder promptBuilder,
            @Value("${gemini.api.key}") String apiKey, AIResponseParser parser) {

        this.promptBuilder = promptBuilder;
        this.parser = parser;

        this.client = new Client.Builder()
                .apiKey(apiKey)
                .build();
    }
    public RiskPredictionResponseDTO generateRiskPrediction (RiskPredicationRequestDTO request){
        promptBuilder.setRiskPredictionPrompt(request.getPatientName(), request.getDateOfBirth(), 
        request.getConditions(), request.getMedications(), request.getAllergies(), 
        request.getRecentVitals(), request.getRecentNotes());

        String prompt = promptBuilder.getRiskPredictionPrompt();

        GenerateContentResponse response = client.models.generateContent("gemini-3-flash-preview", prompt, null);

        return parser.parse(response.text(), RiskPredictionResponseDTO.class);
    }

    public DischargeSummaryResponseDTO generateDischargeSummary(DischargeSummaryRequestDTO request) {
        promptBuilder.setDischargeSummaryPrompt(request.getPatientName(), request.getAdmissionReason(), request.getTreatmentGiven(), 
        request.getMedicationsPrescribed(), request.getFollowUpInstructions(), request.getDoctorNotes());
        String prompt = promptBuilder.getDischargeSummaryPrompt();

        GenerateContentResponse response = client.models.generateContent("gemini-3-flash-preview", prompt, null);

        return parser.parse(response.text(), DischargeSummaryResponseDTO.class);
    }

    public ExplainResponseDTO generateExplanation(ExplainRequestDTO request) {
        promptBuilder.setExplainRequestPrompt(request.getMedicalText(), request.getTargetAudience());
        String prompt = promptBuilder.getExplainRequestPrompt();

        GenerateContentResponse response = client.models.generateContent("gemini-3-flash-preview", prompt, null);
        return parser.parse(response.text(), ExplainResponseDTO.class);
    }

    public ClinicalNotesResponseDTO generateClinicalNotes(ClinicalNotesRequestDTO request) {
        promptBuilder.setClinicalNotesPrompt(request.getRawNotes(), request.getPatientName(), request.getDoctorName());
        String prompt = promptBuilder.getClinicalNotesPrompt();

        GenerateContentResponse response = client.models.generateContent("gemini-3-flash-preview", prompt, null);
        return parser.parse(response.text(), ClinicalNotesResponseDTO.class);
    }
}
