package com.pm.patient_service.security;

import java.util.UUID;

import org.springframework.stereotype.Component;

import com.pm.patient_service.service.PatientService;

import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;


@Component("patientSecurity")
public class PatientSecurity {

    private final PatientService patientService;

    public PatientSecurity(PatientService patientService) {
        this.patientService = patientService;
    }

    public boolean canAccessPatient(UUID patientId, Authentication auth) {
        String role = (String) ((JwtAuthenticationToken) auth)
                .getTokenAttributes().get("role");

        String userId = (String) ((JwtAuthenticationToken) auth)
                .getTokenAttributes().get("userId");

        if ("ROLE_ADMIN".equals(role)) return true;

        if ("ROLE_DOCTOR".equals(role)) {
            return patientService.isPatientAssignedToDoctor(patientId, UUID.fromString(userId));
        }

        if ("ROLE_PATIENT".equals(role)) {
            return patientService.isPatientOwner(patientId, UUID.fromString(userId));
        }

        if ("ROLE_NURSE".equals(role)) {
            return patientService.isPatientInNurseDepartment(patientId, auth);
        }

        return false;
    }
}

