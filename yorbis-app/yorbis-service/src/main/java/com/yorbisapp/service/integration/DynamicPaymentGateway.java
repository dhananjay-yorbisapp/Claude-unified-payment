package com.yorbisapp.service.integration;

import com.yorbisapp.entity.OnboardingWorkflow.ParkingStation;
import org.springframework.stereotype.Component;

/**
 * Replace with actual calls to Monex / NIUM SDKs or REST APIs.
 */
@Component
public class DynamicPaymentGateway {
    /**
     * Onboard a customer with the selected provider.
     * Return true if provider accepted the onboarding request.
     */
    public boolean onboardCustomerWithProvider(ParkingStation parkingStation, String providerCode) {
        // TODO: implement provider-specific API calls, handle errors/retries/logging
        if (providerCode == null) return false;
        var p = providerCode.trim().toUpperCase();
        switch (p) {
            case "MONEX":
            case "NIUM":
                // simulate success
                return true;
            default:
                return false;
        }
    }
}
