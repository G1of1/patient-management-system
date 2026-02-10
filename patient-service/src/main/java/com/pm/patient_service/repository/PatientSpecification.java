package com.pm.patient_service.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.jpa.domain.Specification;

import com.pm.patient_service.dto.PatientSearchCriteriaDTO;
import com.pm.patient_service.model.Patient;

import jakarta.persistence.criteria.Predicate;

/**
 * JPA Specification for flexible patient search.
 */
public class PatientSpecification {

    public static Specification<Patient> searchByMultipleCriteria(PatientSearchCriteriaDTO criteria) {
        return (root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();

            // Name search - case insensitive, partial match
            if (criteria.getName() != null && !criteria.getName().isEmpty()) {
                predicates.add(
                    criteriaBuilder.like(
                        criteriaBuilder.lower(root.get("name")),
                        "%" + criteria.getName().toLowerCase() + "%"
                    )
                );
            }

            // Email search - exact match
            if (criteria.getEmail() != null && !criteria.getEmail().isEmpty()) {
                predicates.add(
                    criteriaBuilder.like(
                        criteriaBuilder.lower(root.get("email")),
                        "%" + criteria.getEmail().toLowerCase() + "%"
                    )
                );
            }

            // Address search - case insensitive, partial match
            if (criteria.getAddress() != null && !criteria.getAddress().isEmpty()) {
                predicates.add(
                    criteriaBuilder.like(
                        criteriaBuilder.lower(root.get("address")),
                        "%" + criteria.getAddress().toLowerCase() + "%"
                    )
                );
            }

            // Date of birth range
            if (criteria.getDateOfBirthFrom() != null) {
                predicates.add(
                    criteriaBuilder.greaterThanOrEqualTo(
                        root.get("dateOfBirth"),
                        criteria.getDateOfBirthFrom()
                    )
                );
            }

            if (criteria.getDateOfBirthTo() != null) {
                predicates.add(
                    criteriaBuilder.lessThanOrEqualTo(
                        root.get("dateOfBirth"),
                        criteria.getDateOfBirthTo()
                    )
                );
            }

            // Registered date range
            if (criteria.getRegisteredDateFrom() != null) {
                predicates.add(
                    criteriaBuilder.greaterThanOrEqualTo(
                        root.get("registeredDate"),
                        criteria.getRegisteredDateFrom()
                    )
                );
            }

            if (criteria.getRegisteredDateTo() != null) {
                predicates.add(
                    criteriaBuilder.lessThanOrEqualTo(
                        root.get("registeredDate"),
                        criteria.getRegisteredDateTo()
                    )
                );
            }

            return criteriaBuilder.and(predicates.toArray(Predicate[]::new));
        };
    }
}
