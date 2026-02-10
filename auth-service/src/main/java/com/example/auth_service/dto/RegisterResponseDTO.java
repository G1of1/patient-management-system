package com.example.auth_service.dto;

public class RegisterResponseDTO {
    private String message;
    private String email;
    private Boolean success;

    public RegisterResponseDTO() {
    }

    public RegisterResponseDTO(String message, String email, Boolean success) {
        this.message = message;
        this.email = email;
        this.success = success;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Boolean getSuccess() {
        return success;
    }

    public void setSuccess(Boolean success) {
        this.success = success;
    }
}
