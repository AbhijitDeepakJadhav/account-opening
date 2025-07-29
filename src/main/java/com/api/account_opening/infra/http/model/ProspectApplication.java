package com.api.account_opening.infra.http.model;

import com.api.account_opening.infra.http.model.application.*;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ProspectApplication {

    private String applicationId;
    private String status;
    private String fullName; // Full name of the applicant
    private String email; // Email address
    private String phoneNumber; // Contact number
    private String dateOfBirth; // Date of birth in YYYY-MM-DD format
    private String address; // Residential address
    private String accountType; // Type of account (e.g., Savings, Current)
    private String idProofType; // Type of ID proof (e.g., Aadhar, Passport)
    private String idProofNumber; // ID proof number
    private Double initialDeposit; // Initial deposit amount
    private String nomineeName; // Name of the nominee (optional)
    private PersonalDetails personalDetails; // Nested object for personal information
    private ContactDetails contactDetails; // Nested object for contact information
    private AddressDetails addressDetails; // Nested object for detailed address
    private NomineeDetails nomineeDetails; // Nested object for nominee information
    private EmploymentDetails employmentDetails; // Nested object for employment information
}
