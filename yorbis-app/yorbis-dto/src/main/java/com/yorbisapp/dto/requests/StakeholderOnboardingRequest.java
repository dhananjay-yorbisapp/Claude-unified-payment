package com.yorbisapp.dto.requests;

import java.math.BigDecimal;

import jakarta.validation.constraints.*;
import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StakeholderOnboardingRequest {
    @NotBlank
    private StakeholderType stakeholderType; // INDIVIDUAL or CORPORATE

    private String userGuid; // Guid of the user initiating the request

    // Individual fields
    private String firstName;
    private String lastName;
    @Email
    private String email;
    private String phone;
    private String country;
    private String addressLineOne;
    private String addressLineTwo;
    private String city;
    private String state;
    private String zip;
    private String dob; // ISO date string, optional
    private BigDecimal ownershipPercentage;
    private Boolean beneficialOwner;
    private String documentType;
    private String documentNumber;
    private String documentExpiry; // ISO date string
    private String documentCountry;
    private String ssn; // US-only field (last4)

    // Corporate fields
    private String companyName;
    private String registrationNumber;
    private String taxId;
    private String registrationCountry;
    private String position;
    private String industry;
    private boolean isStakeholder;

    public enum StakeholderType {
        INDIVIDUAL, CORPORATE
    }
}
