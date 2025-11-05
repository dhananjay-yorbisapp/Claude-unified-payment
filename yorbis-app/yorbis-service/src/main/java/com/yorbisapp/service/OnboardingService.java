package com.yorbisapp.service;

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

import org.springframework.data.domain.Pageable;

import java.util.List;

public interface OnboardingService {
    //ApiResponse<InitOnboardingResponse> initOnboarding(InitOnboardingRequest request, UserPrincipal principal);
    OnboardingResponse submitCorporateOnboarding(CorporateOnboardingRequest request);
    ApiResponse<ApplicantOnboardingResponse> submitApplicantOnboarding(String userGuid,ApplicantOnboardingRequest request);
    ApiResponse<CompanyOnboardingResponse> submitCompanyOnboarding(String userGuid, CompanyOnboardingRequest request);
    ApiResponse<List<StakeholderOnboardingResponse>> onboardStakeholder(String userGuid, List<StakeholderOnboardingRequest> request);
    ApiResponse<List<ParkingStationResponse>> getPendingOnboardings(Pageable pageable);
    ApiResponse<ParkingStationResponse> approveOnboarding(String parkingGuid, String selectedProvider);
    ApiResponse<ParkingStationResponse> rejectOnboarding(String parkingGuid, String reason);
    OnboardingResponse resumeOnboarding(String parkingGuid);
    OnboardingStatusResponse getOnboardingStatus(String parkingGuid);
    
}
