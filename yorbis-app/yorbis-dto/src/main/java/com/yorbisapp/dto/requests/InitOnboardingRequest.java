package com.yorbisapp.dto.requests;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InitOnboardingRequest {
    // Optional: if user picks existing company they can send companyGuid
    private String companyGuid;
    // Optional initial company name if new company to be created
    private String companyName;
}
