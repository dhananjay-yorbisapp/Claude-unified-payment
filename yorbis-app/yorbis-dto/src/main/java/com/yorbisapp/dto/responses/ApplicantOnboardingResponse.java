package com.yorbisapp.dto.responses;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ApplicantOnboardingResponse {
    private String userGuid;
    private Long userId;
    private Long companyId;
    private String status;
}