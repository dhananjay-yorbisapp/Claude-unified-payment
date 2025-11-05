// src/main/java/com/yorbisapp/dto/responses/OnboardingStatusResponse.java
package com.yorbisapp.dto.responses;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class OnboardingStatusResponse {
    private String parkingGuid;
    private String status;
    private String assignedProvider;

    public static OnboardingStatusResponse of(String parkingGuid, String status) {
        return new OnboardingStatusResponse(parkingGuid, status, null);
    }
}
