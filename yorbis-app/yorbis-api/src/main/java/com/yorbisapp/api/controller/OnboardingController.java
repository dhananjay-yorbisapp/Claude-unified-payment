package com.yorbisapp.api.controller;

import com.yorbisapp.dto.requests.ApplicantOnboardingRequest;
import com.yorbisapp.dto.requests.CompanyOnboardingRequest;
import com.yorbisapp.dto.requests.CorporateOnboardingRequest;
import com.yorbisapp.dto.requests.StakeholderOnboardingRequest;
import com.yorbisapp.dto.responses.ApiResponse;
import com.yorbisapp.dto.responses.ApplicantOnboardingResponse;
import com.yorbisapp.dto.responses.CompanyOnboardingResponse;
import com.yorbisapp.dto.responses.OnboardingResponse;
import com.yorbisapp.dto.responses.OnboardingStatusResponse;
import com.yorbisapp.dto.responses.ParkingStationResponse;
import com.yorbisapp.dto.responses.StakeholderOnboardingResponse;
import com.yorbisapp.service.OnboardingService;

import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/onboarding")
//@RequiredArgsConstructor
public class OnboardingController {

    private final OnboardingService onboardingService;

    public OnboardingController(OnboardingService onboardingService) {
        this.onboardingService = onboardingService;
    }

    @PostMapping("/applicantOnboarding")
    public ApiResponse<ApplicantOnboardingResponse> applicantOnboarding(@Validated @RequestBody ApplicantOnboardingRequest req) {
        return onboardingService.submitApplicantOnboarding(req.getUserGuid(), req);
    }

    @PostMapping("/companyOnboarding")
    public ApiResponse<CompanyOnboardingResponse> companyOnboarding(@Validated @RequestBody CompanyOnboardingRequest req) {
        return onboardingService.submitCompanyOnboarding(req.getUserGuid(),req);
    }

    @PostMapping("/stakeholderOnboarding")
    public ApiResponse<List<StakeholderOnboardingResponse>> stakeholderOnboarding(@Validated @RequestBody List<StakeholderOnboardingRequest> req) {
        if (req == null || req.isEmpty()) {
        throw new IllegalArgumentException("Stakeholder list cannot be empty");
    }

    // Assuming all stakeholders share the same userGuid (common in onboarding flow)
    String userGuid = req.get(0).getUserGuid();

        return onboardingService.onboardStakeholder(userGuid,req);
    }

    @PostMapping("/corporateOnboarding")
    public ResponseEntity<OnboardingResponse> corporateOnboarding(@Validated @RequestBody CorporateOnboardingRequest req) {
        return ResponseEntity.ok(onboardingService.submitCorporateOnboarding(req));
    }

    @GetMapping("/resumeOnboarding")
    public ResponseEntity<OnboardingResponse> resumeOnboarding(@RequestParam(name="parkingGuid") String parkingGuid) {
        return ResponseEntity.ok(onboardingService.resumeOnboarding(parkingGuid));
    }

    @GetMapping("/status/{parkingGuid}")
    public ResponseEntity<OnboardingStatusResponse> getStatus(@PathVariable("parkingGuid") String parkingGuid) {
        return ResponseEntity.ok(onboardingService.getOnboardingStatus(parkingGuid));
    }

    // Admin endpoints
    @GetMapping("/admin/pending")
    public ApiResponse<List<ParkingStationResponse>> getPending(
        @RequestParam(name = "page", defaultValue = "0") int page,
        @RequestParam(name = "size", defaultValue = "20") int size) {
        return onboardingService.getPendingOnboardings(PageRequest.of(page, size));
    }

    @PostMapping("/admin/approve")
    public ApiResponse<ParkingStationResponse> approve(@RequestParam(name="parkingGuid") String parkingGuid,
                                                      @RequestParam(name="provider") String provider) {
        return onboardingService.approveOnboarding(parkingGuid, provider);
    }

    @PostMapping("/admin/reject")
    public ApiResponse<ParkingStationResponse> reject(@RequestParam(name="parkingGuid") String parkingGuid,
                                                     @RequestParam(name="reason") String reason) {
        return onboardingService.rejectOnboarding(parkingGuid, reason);
    }
}
