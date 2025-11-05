package com.yorbisapp.dto.requests;


import java.math.BigDecimal;
import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class ApplicantOnboardingRequest {
    private String companyGuid;
    private String userGuid;
    private String firstName;
    private String lastName;
    private String addressLineOne;
    private String addressLineTwo;
    private String city;
    private String state;
    private String zip;
    private String country;
    private String nationality;
    private LocalDate dob;
    private String ssn;
    private String position;
    private boolean controlProng;
    private String jobTitle; // required for monex
    private BigDecimal ownershipShare;

    // if its other than US
    private String documentType;
    private String documentNumber;
    private String documentExpiry;
    private String documentCountry;

    
    //private String applicantDataEncrypted;
}
