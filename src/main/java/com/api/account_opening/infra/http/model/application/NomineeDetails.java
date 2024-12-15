package com.api.account_opening.infra.http.model.application;

import lombok.Data;

@Data
public class NomineeDetails {
    private String nomineeName;
    private String nomineeRelation; // Relation to the nominee
    private String nomineeDateOfBirth;
}
