package com.api.account_opening.infra.http.model.application;

import lombok.Data;

@Data
public class PersonalDetails {
    private String fullName;
    private String dateOfBirth;
    private Gender gender; // Gender of the applicant
    private MartialStatus maritalStatus; // Marital status

    private enum Gender {
        MALE,
        FEMALE;
    }

    private enum MartialStatus {
        MARRIED,
        SINGLE,
        DIVORCED,
        WIDOWED;
    }
}
