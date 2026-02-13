package com.pm.ai_service.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pm.ai_service.dto.request.ClinicalNotesRequestDTO;
import com.pm.ai_service.dto.request.DischargeSummaryRequestDTO;
import com.pm.ai_service.dto.request.ExplainRequestDTO;
import com.pm.ai_service.dto.request.RiskPredicationRequestDTO;
import com.pm.ai_service.dto.response.ClinicalNotesResponseDTO;
import com.pm.ai_service.dto.response.DischargeSummaryResponseDTO;
import com.pm.ai_service.dto.response.ExplainResponseDTO;
import com.pm.ai_service.dto.response.RiskPredictionResponseDTO;
import com.pm.ai_service.service.AIService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/ai")
@Tag(name = "AI", description = "API for AI services.")
public class AIController {
    private final AIService aiService;
    
    public AIController(AIService aiService) {
        this.aiService = aiService;
    }

    @PostMapping("generate-risk-prediction")
    @Operation(summary = "Generate risk prediction for patient.")
    public ResponseEntity<RiskPredictionResponseDTO> generateRiskPrediction(@RequestBody RiskPredicationRequestDTO request) {
        RiskPredictionResponseDTO riskPrediction = aiService.generateRiskPrediction(request);
        return ResponseEntity.ok(riskPrediction);
    }

    @PostMapping("generate-discharge-summary")
    @Operation(summary = "Generate discharge notes for patient.")
    public ResponseEntity<DischargeSummaryResponseDTO> generateDischargeSummary(@RequestBody DischargeSummaryRequestDTO request) {
        DischargeSummaryResponseDTO dischargeSummary = aiService.generateDischargeSummary(request);
        return ResponseEntity.ok(dischargeSummary);
    }

    @PostMapping("generate-explanation")
    @Operation(summary = "Generate explanation for patient.")
    public ResponseEntity<ExplainResponseDTO> generateExplanation(@RequestBody ExplainRequestDTO request) {
        ExplainResponseDTO explanation = aiService.generateExplanation(request);
        return ResponseEntity.ok(explanation);
    }

    @PostMapping("generate-clinical-notes")
    @Operation(summary = "Generate clinical notes for patient.")
    public ResponseEntity<ClinicalNotesResponseDTO> generateClinicalNotes(@RequestBody ClinicalNotesRequestDTO request) {
        ClinicalNotesResponseDTO notes = aiService.generateClinicalNotes(request);
        return ResponseEntity.ok(notes);
    }
}
