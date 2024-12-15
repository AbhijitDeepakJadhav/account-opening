package com.api.account_opening.infra.http.model.application;

import lombok.Data;

@Data
public class ContactDetails {
    private String email;
    private String phoneNumber;
    private String alternatePhoneNumber; // Optional
}
