package com.api.account_opening.infra.http.model.application;

import lombok.Data;

@Data
public class EmploymentDetails {
    private String employerName;
    private String jobTitle;
    private Double annualIncome;
    private EmploymentType employmentType; // e.g., Salaried, Self-employed

    private enum EmploymentType {
        SALARIED,
        SELF_EMPLOYED;
    }
}
