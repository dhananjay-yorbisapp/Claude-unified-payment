package com.yorbisapp.dto.responses;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InitOnboardingResponse {
    private String onboardingGuid;
    private String companyGuid;
}