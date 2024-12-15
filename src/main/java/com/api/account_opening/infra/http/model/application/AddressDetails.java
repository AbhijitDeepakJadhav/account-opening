package com.api.account_opening.infra.http.model.application;

import lombok.Data;

@Data
public class AddressDetails {
    private String permanentAddress;
    private String correspondenceAddress; // Optional
    private String city;
    private String state;
    private String postalCode;
}
