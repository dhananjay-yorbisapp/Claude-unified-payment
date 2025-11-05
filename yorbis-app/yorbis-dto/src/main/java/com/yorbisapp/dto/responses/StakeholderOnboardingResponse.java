package com.yorbisapp.dto.responses;


import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StakeholderOnboardingResponse {
    private String stakeholderGuid;      // user.guid for individual, generated guid for corporate
    private String stakeholderType;      // INDIVIDUAL | CORPORATE
    private String name;                 // first+last for individual or companyName for corporate
    private String email;
    private String phone;
    private Long userId;                 // for individuals
    private String companyName;            // for corporate stakeholder record id
    private Long companyId;              // parent company id
    private String status;
    private String registrationNumber; // for corporate
}

