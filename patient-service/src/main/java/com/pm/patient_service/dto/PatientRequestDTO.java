package com.pm.patient_service.dto;

import com.pm.patient_service.dto.validators.CreatePatientValidationGroup;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class PatientRequestDTO {
    @NotBlank
    @Size(max = 100, message = "Name cannot exceed 100 characters")
    private String name;

    @NotBlank(message = "Email is required.")
    @Email(message = "Email should be valid.")
    private String email;

    @NotBlank(message = "Address is required.")
    private String address;

    @NotBlank(message = "Date of Birth is required.")
    private String dateofBirth;

    @NotBlank(groups = CreatePatientValidationGroup.class, message = "Registered date is required.")
    private String registeredDate;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getEmail() {
            return email;
        }

        public void setEmail(@NotBlank(message = "Email is required.") @Email(message = "Email should be valid.") String email) {
            this.email = email;
        }

        public String getAddress() {
            return address;
        }

        public void setAddress(@NotBlank(message = "Address is required.") String address) {
            this.address = address;
        }

        public String getDateofBirth() {
            return dateofBirth;
        }

        public void setDateofBirth(@NotBlank(message = "Date of Birth is required.") String dateofBirth) {
            
            this.dateofBirth = dateofBirth;
        }

        public String getRegisteredDate() {
            return registeredDate;
        }

        public void setRegisteredDate(String registeredDate) {
            this.registeredDate = registeredDate;
        }
}
