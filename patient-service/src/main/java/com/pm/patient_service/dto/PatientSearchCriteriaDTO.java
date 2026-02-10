package com.pm.patient_service.dto;

import java.time.LocalDate;

/**
 * DTO for patient search criteria.
 * All fields are optional for flexible filtering.
 */
public class PatientSearchCriteriaDTO {
    private String name;
    private String email;
    private String address;
    private LocalDate dateOfBirthFrom;
    private LocalDate dateOfBirthTo;
    private LocalDate registeredDateFrom;
    private LocalDate registeredDateTo;

    // Pagination
    private Integer page;
    private Integer pageSize;
    private String sortBy; // e.g., "name", "registeredDate"
    private String sortOrder; // "asc" or "desc"

    // Constructors
    public PatientSearchCriteriaDTO() {
    }

    public PatientSearchCriteriaDTO(String name, String email, String address) {
        this.name = name;
        this.email = email;
        this.address = address;
        this.page = 0;
        this.pageSize = 20;
        this.sortBy = "registeredDate";
        this.sortOrder = "desc";
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public LocalDate getDateOfBirthFrom() {
        return dateOfBirthFrom;
    }

    public void setDateOfBirthFrom(LocalDate dateOfBirthFrom) {
        this.dateOfBirthFrom = dateOfBirthFrom;
    }

    public LocalDate getDateOfBirthTo() {
        return dateOfBirthTo;
    }

    public void setDateOfBirthTo(LocalDate dateOfBirthTo) {
        this.dateOfBirthTo = dateOfBirthTo;
    }

    public LocalDate getRegisteredDateFrom() {
        return registeredDateFrom;
    }

    public void setRegisteredDateFrom(LocalDate registeredDateFrom) {
        this.registeredDateFrom = registeredDateFrom;
    }

    public LocalDate getRegisteredDateTo() {
        return registeredDateTo;
    }

    public void setRegisteredDateTo(LocalDate registeredDateTo) {
        this.registeredDateTo = registeredDateTo;
    }

    public Integer getPage() {
        return page != null ? page : 0;
    }

    public void setPage(Integer page) {
        this.page = page;
    }

    public Integer getPageSize() {
        return pageSize != null ? pageSize : 20;
    }

    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }

    public String getSortBy() {
        return sortBy != null ? sortBy : "registeredDate";
    }

    public void setSortBy(String sortBy) {
        this.sortBy = sortBy;
    }

    public String getSortOrder() {
        return sortOrder != null ? sortOrder : "desc";
    }

    public void setSortOrder(String sortOrder) {
        this.sortOrder = sortOrder;
    }
}
