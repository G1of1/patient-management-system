package com.pm.ai_service.util;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;

@Component
public class AIResponseParser {

    private final ObjectMapper objectMapper = new ObjectMapper();

    public <T> T parse(String aiText, Class<T> clazz) {
        try {
            String cleaned = aiText
                    .replace("```json", "")
                    .replace("```", "")
                    .trim();

            return objectMapper.readValue(cleaned, clazz);

        } catch (Exception e) {
            throw new RuntimeException("Failed to parse AI response: " + aiText, e);
        }
    }
}

