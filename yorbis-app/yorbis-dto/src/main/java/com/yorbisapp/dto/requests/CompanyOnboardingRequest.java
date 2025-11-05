package com.yorbisapp.dto.requests;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CompanyOnboardingRequest {

    private String userGuid; // userGuid of the requester
    @NotNull(message = "Company ID is required")
    private Long companyId;

    @NotBlank(message = "Company name is required")
    private String companyName;

    private String dbaName;

    @NotBlank(message = "Business type is required")
    private String businessType;

    @NotNull(message="Tax Id is required")
    private String taxId;

    private String description;

    private String addressLineOne;
    private String addressLineTwo;
    private String city;
    private String state;
    private String zip;
    private String country;

    private String phoneCode;
    private String companyPhone;
    private String website;
    private String email;

    @NotBlank(message = "accountUse is required")
    private String accountUse;

    @NotBlank(message = "operationCountry is required")
    private String operationCountry;
    private String industry;
    private BigDecimal turnover;
    private Integer employees;
    private String regulatoryRegion;
    private BigDecimal expectedMonthlyVolume;

    @NotNull(message="Filing date is required")
    private LocalDate filingDate;
}
