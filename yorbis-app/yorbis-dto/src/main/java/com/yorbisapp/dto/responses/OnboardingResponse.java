package com.yorbisapp.dto.responses;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class OnboardingResponse {
    private boolean success;
    private String message;
    private String parkingGuid;

    public static OnboardingResponse ok(String message, String parkingGuid) {
        return new OnboardingResponse(true, message, parkingGuid);
    }
    public static OnboardingResponse fail(String message) {
        return new OnboardingResponse(false, message, null);
    }
}
