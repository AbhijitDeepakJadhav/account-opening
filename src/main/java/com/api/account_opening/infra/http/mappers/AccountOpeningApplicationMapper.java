package com.api.account_opening.infra.http.mappers;

import com.api.account_opening.AccountOpeningApplication;
import com.api.account_opening.infra.http.model.AccountOpeningApplicationRequest;
import com.api.account_opening.infra.http.model.ProspectApplication;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class AccountOpeningApplicationMapper {

    public ProspectApplication mapApplicationToProspect(AccountOpeningApplicationRequest application) {
        return ProspectApplication.builder()
                .applicationId("ACC" + Math.abs(UUID.randomUUID().getMostSignificantBits() % 10000000000L)) // Generate a unique ID for the prospect application
                .status("PENDING") // Set the initial status to "PENDING"
                .fullName(application.getFullName())
                .email(application.getEmail())
                .phoneNumber(application.getPhoneNumber())
                .dateOfBirth(application.getDateOfBirth())
                .address(application.getAddress())
                .accountType(application.getAccountType())
                .idProofType(application.getIdProofType())
                .idProofNumber(application.getIdProofNumber())
                .initialDeposit(application.getInitialDeposit())
                .nomineeName(application.getNomineeName())
                .personalDetails(application.getPersonalDetails())
                .contactDetails(application.getContactDetails())
                .addressDetails(application.getAddressDetails())
                .nomineeDetails(application.getNomineeDetails())
                .employmentDetails(application.getEmploymentDetails())
                .build();
    }

}
