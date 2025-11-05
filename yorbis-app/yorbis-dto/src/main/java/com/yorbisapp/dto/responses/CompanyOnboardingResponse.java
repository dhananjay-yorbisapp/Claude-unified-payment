package com.yorbisapp.dto.responses;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CompanyOnboardingResponse {
    private String userGuid;
    private String companyGuid;
    private Long companyId;
    private String companyName;
    private String status;
}

