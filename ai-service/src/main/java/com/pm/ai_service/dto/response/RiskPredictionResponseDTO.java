package com.pm.ai_service.dto.response;
import java.util.List;

public class RiskPredictionResponseDTO {

    private List<RiskDTO> risks;

    public static class RiskDTO {
        private String risk;
        private String reason;
        private List<String> preventativeActions;

        public String getRisk() {
            return risk;
        }

        public void setRisk(String risk) {
            this.risk = risk;
        }

        public String getReason() {
            return reason;
        }

        public void setReason(String reason) {
            this.reason = reason;
        }

        public List<String> getPreventativeActions() {
            return preventativeActions;
        }

        public void setPreventativeActions(List<String> preventativeActions) {
            this.preventativeActions = preventativeActions;
        }
    }

    public List<RiskDTO> getRisks() {
        return risks;
    }

    public void setRisks(List<RiskDTO> risks) {
        this.risks = risks;
    }
}
