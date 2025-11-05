package com.yorbisapp.service;

import com.yorbisapp.dto.enums.ResponseCode;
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
import com.yorbisapp.entity.OnboardingWorkflow.OnboardingHistory;
import com.yorbisapp.entity.OnboardingWorkflow.OnboardingHistory.OnboardingAction;
import com.yorbisapp.entity.OnboardingWorkflow.ParkingStation.SubmissionStatus;
import com.yorbisapp.entity.PaymentGateway.PaymentProvider;
import com.yorbisapp.repository.CoreEntities.CompanyRepository;
import com.yorbisapp.repository.CoreEntities.StakeholderRepository;
import com.yorbisapp.repository.CoreEntities.UserCompanyMappingRepository;
import com.yorbisapp.repository.CoreEntities.UserRepository;
import com.yorbisapp.repository.OnboardingWorkflow.OnboardingDocumentRepository;
import com.yorbisapp.repository.OnboardingWorkflow.OnboardingHistoryRepository;
import com.yorbisapp.repository.OnboardingWorkflow.ParkingStationRepository;
import com.yorbisapp.entity.CoreEntities.Company;
import com.yorbisapp.entity.CoreEntities.Stakeholder;
import com.yorbisapp.entity.CoreEntities.User;
import com.yorbisapp.entity.CoreEntities.UserCompanyMapping;
import com.yorbisapp.entity.CoreEntities.Company.CompanyStatus;
import com.yorbisapp.entity.OnboardingWorkflow.OnboardingDocument;
import com.yorbisapp.entity.OnboardingWorkflow.ParkingStation;
import com.yorbisapp.service.integration.DynamicPaymentGateway;
import com.yorbisapp.service.notifier.Notifier;
import com.yorbisapp.service.util.ResponseBuilder;

import org.apache.catalina.connector.Response;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
// @RequiredArgsConstructor
public class OnboardingServiceImpl implements OnboardingService {

    private final ParkingStationRepository parkingRepo;
    private final OnboardingDocumentRepository documentRepo;
    private final OnboardingHistoryRepository historyRepo;
    private final DynamicPaymentGateway paymentGateway;
    private final Notifier notifier;
    private final UserRepository userRepo;
    private final CompanyRepository companyRepo;
    private final UserCompanyMappingRepository mappingRepo;
    private final StakeholderRepository stakeholderRepo;

    public OnboardingServiceImpl(ParkingStationRepository parkingRepo,
            OnboardingDocumentRepository documentRepo,
            OnboardingHistoryRepository historyRepo,
            DynamicPaymentGateway paymentGateway,
            Notifier notifier,
            UserRepository userRepo,
            CompanyRepository companyRepo,
            UserCompanyMappingRepository mappingRepo,
            StakeholderRepository stakeholderRepo) {
        this.parkingRepo = parkingRepo;
        this.documentRepo = documentRepo;
        this.historyRepo = historyRepo;
        this.paymentGateway = paymentGateway;
        this.notifier = notifier;
        this.userRepo = userRepo;
        this.companyRepo = companyRepo;
        this.mappingRepo = mappingRepo;
        this.stakeholderRepo = stakeholderRepo;
    }

    public Company initCorporateUser(String email, String password, String companyName) {
        if (userRepo.findByEmailIgnoreCase(email).isPresent()) {
            throw new RuntimeException("Email already exists");
        }

        User user = User.builder()
                .email(email)
                .passwordHash(password) // hash in real apps
                .userType(User.UserType.CORPORATE)
                .build();
        userRepo.save(user);

        Company company = Company.builder()
                .companyName(companyName)
                .status(Company.CompanyStatus.DRAFT)
                .createdByUser(user)
                .build();
        companyRepo.save(company);

        UserCompanyMapping mapping = UserCompanyMapping.builder()
                .user(user)
                .company(company)
                .userRole(UserCompanyMapping.UserRole.ADMIN)
                .status(UserCompanyMapping.MappingStatus.ACTIVE)
                .build();
        mappingRepo.save(mapping);

        return company;
    }

    @Override
    @Transactional
    public OnboardingResponse submitCorporateOnboarding(CorporateOnboardingRequest request) {
        // create or update a ParkingStation entry
        ParkingStation ps;
        if (request.getParkingGuid() != null) {
            ps = parkingRepo.findByParkingGuid(request.getParkingGuid())
                    .orElseGet(() -> buildNewParkingStation(request.getCustomer(), request.getCompany(),
                            request.getOnboardingDataEncrypted()));
            // update payload if provided
            ps.setOnboardingDataEncrypted(request.getOnboardingDataEncrypted());
        } else {
            ps = buildNewParkingStation(request.getCustomer(), request.getCompany(),
                    request.getOnboardingDataEncrypted());
        }

        ps.setSubmissionStatus(ParkingStation.SubmissionStatus.SUBMITTED);
        ps.setSubmittedAt(LocalDateTime.now());
        parkingRepo.save(ps);

        saveHistory(ps, OnboardingAction.SUBMITTED, "Corporate onboarding submitted");
        notifier.notifyUser(ps.getCustomer().getEmail(), "Onboarding submitted",
                "Your corporate onboarding is submitted and pending review.");

        return OnboardingResponse.ok("Submitted and pending review", ps.getParkingGuid());
    }

    /*
     * @Override
     * 
     * @Transactional
     * public OnboardingResponse
     * submitApplicantOnboarding(ApplicantOnboardingRequest request) {
     * ParkingStation ps;
     * if (request.getParkingGuid() != null) {
     * ps = parkingRepo.findByParkingGuid(request.getParkingGuid())
     * .orElseGet(() -> buildNewParkingStation(request.getApplicant(), null,
     * request.getOnboardingDataEncrypted()));
     * ps.setOnboardingDataEncrypted(request.getOnboardingDataEncrypted());
     * } else {
     * ps = buildNewParkingStation(request.getApplicant(), null,
     * request.getOnboardingDataEncrypted());
     * }
     * 
     * ps.setSubmissionStatus(ParkingStation.SubmissionStatus.SUBMITTED);
     * ps.setSubmittedAt(LocalDateTime.now());
     * parkingRepo.save(ps);
     * 
     * saveHistory(ps, OnboardingAction.SUBMITTED,
     * "Applicant onboarding submitted");
     * notifier.notifyUser(ps.getCustomer().getEmail(), "Onboarding submitted",
     * "Your onboarding is submitted and pending review.");
     * 
     * return OnboardingResponse.ok("Submitted and pending review",
     * ps.getParkingGuid());
     * }
     */

    private ParkingStation buildNewParkingStation(Object maybeUser, Object maybeCompany, String encryptedPayload) {
        ParkingStation ps = ParkingStation.builder()
                .parkingGuid(UUID.randomUUID().toString())
                .onboardingDataEncrypted(encryptedPayload)
                .submissionStatus(ParkingStation.SubmissionStatus.SUBMITTED)
                .submittedAt(LocalDateTime.now())
                .build();

        if (maybeUser != null)
            ps.setCustomer((com.yorbisapp.entity.CoreEntities.User) maybeUser);
        if (maybeCompany != null)
            ps.setCompany((com.yorbisapp.entity.CoreEntities.Company) maybeCompany);
        return ps;
    }

    @Override
    public ApiResponse<List<ParkingStationResponse>> getPendingOnboardings(Pageable pageable) {
        List<ParkingStation> pendingStations = parkingRepo.findBySubmissionStatus(SubmissionStatus.SUBMITTED, pageable);
        List<ParkingStationResponse> responses = pendingStations.stream()
                .map(ps -> ParkingStationResponse.builder()
                        .parkingGuid(ps.getParkingGuid())
                        .customerName(ps.getCustomer() != null
                                ? ps.getCustomer().getFirstName() + " " + ps.getCustomer().getLastName()
                                : "N/A")
                        .customerId(ps.getCustomer() != null ? ps.getCustomer().getUserId() : null)
                        .companyName(ps.getCompany() != null ? ps.getCompany().getCompanyName() : "N/A")
                        .companyId(ps.getCompany() != null ? ps.getCompany().getCompanyId() : null)
                        .submissionStatus(ps.getSubmissionStatus().name())
                        .submittedAt(ps.getSubmittedAt())
                        .build())
                .collect(Collectors.toList());

        return ResponseBuilder.success(
                "Pending onboardings retrieved",
                "List of pending parking station onboardings",
                responses);
    }

    @Override
    @Transactional
    public ApiResponse<ParkingStationResponse> approveOnboarding(String parkingGuid, String selectedProvider) {
        var opt = parkingRepo.findByParkingGuid(parkingGuid);
        if (opt.isEmpty())
            return ResponseBuilder.error(
                    ResponseCode.ONBOARDING_NOT_FOUND,
                    "Onboarding not found",
                    "No onboarding found for the provided parking GUID",
                    HttpStatus.NOT_FOUND);
        ParkingStation ps = opt.get();

        // mark under review/approved
        ps.setSubmissionStatus(ParkingStation.SubmissionStatus.UNDER_REVIEW);
        ps.setReviewedAt(LocalDateTime.now());
        parkingRepo.save(ps);
        saveHistory(ps, OnboardingAction.UNDER_REVIEW, "Admin started review");

        // call provider onboarding
        boolean ok = paymentGateway.onboardCustomerWithProvider(ps, selectedProvider);
        if (!ok) {
            ps.setSubmissionStatus(ParkingStation.SubmissionStatus.REJECTED);
            ps.setRejectionReason("Provider onboarding failed: " + selectedProvider);
            ps.setReviewedAt(LocalDateTime.now());
            parkingRepo.save(ps);
            saveHistory(ps, OnboardingAction.REJECTED, "Provider onboarding failed");
            notifier.notifyUser(ps.getCustomer().getEmail(), "Onboarding failed",
                    "Provider onboarding failed for " + selectedProvider);
            return ResponseBuilder.error(
                    ResponseCode.INTERNAL_SERVER_ERROR,
                    "Provider onboarding failed",
                    "Failed to onboard with the selected provider: " + selectedProvider,
                    HttpStatus.INTERNAL_SERVER_ERROR);
        }

        // success path
        ps.setAssignedProvider(PaymentProvider.builder().providerCode(selectedProvider).build());
        ps.setSubmissionStatus(ParkingStation.SubmissionStatus.APPROVED_TO_PROVIDER);
        ps.setApprovedAt(LocalDateTime.now());
        parkingRepo.save(ps);

        // create mapping (simplified - implement a mapping entity as needed)
        saveHistory(ps, OnboardingAction.PROVIDER_ASSIGNED, "Assigned provider: " + selectedProvider);
        saveHistory(ps, OnboardingAction.APPROVED, "Approved to provider");

        notifier.notifyUser(ps.getCustomer().getEmail(), "Onboarding approved",
                "Your onboarding is approved and sent to provider: " + selectedProvider);

        return ResponseBuilder.success(
                "Onboarding approved",
                "Onboarding approved and sent to provider: " + selectedProvider,
                ParkingStationResponse.builder()
                        .parkingGuid(ps.getParkingGuid())
                        .customerName(ps.getCustomer() != null
                                ? ps.getCustomer().getFirstName() + " " + ps.getCustomer().getLastName()
                                : "N/A")
                        .customerId(ps.getCustomer() != null ? ps.getCustomer().getUserId() : null)
                        .companyName(ps.getCompany() != null ? ps.getCompany().getCompanyName() : "N/A")
                        .companyId(ps.getCompany() != null ? ps.getCompany().getCompanyId() : null)
                        .submissionStatus(ps.getSubmissionStatus().name())
                        .submittedAt(ps.getSubmittedAt())
                        .build());
    }

    @Override
    @Transactional
    public ApiResponse<ParkingStationResponse> rejectOnboarding(String parkingGuid, String reason) {
        var opt = parkingRepo.findByParkingGuid(parkingGuid);
        if (opt.isEmpty())
            return ResponseBuilder.error(
                    ResponseCode.ONBOARDING_NOT_FOUND,
                    "Onboarding not found",
                    "No onboarding found for the provided parking GUID",
                    HttpStatus.NOT_FOUND);
        ParkingStation ps = opt.get();
        ps.setSubmissionStatus(ParkingStation.SubmissionStatus.REJECTED);
        ps.setRejectionReason(reason);
        ps.setReviewedAt(LocalDateTime.now());
        parkingRepo.save(ps);
        saveHistory(ps, OnboardingAction.REJECTED, reason);

        notifier.notifyUser(ps.getCustomer().getEmail(), "Onboarding rejected",
                "Your onboarding has been rejected: " + reason);
        return ResponseBuilder.success(
                "Onboarding rejected",
                "Onboarding has been rejected",
                ParkingStationResponse.builder()
                        .parkingGuid(ps.getParkingGuid())
                        .customerName(ps.getCustomer() != null
                                ? ps.getCustomer().getFirstName() + " " + ps.getCustomer().getLastName()
                                : "N/A")
                        .customerId(ps.getCustomer() != null ? ps.getCustomer().getUserId() : null)
                        .companyName(ps.getCompany() != null ? ps.getCompany().getCompanyName() : "N/A")
                        .companyId(ps.getCompany() != null ? ps.getCompany().getCompanyId() : null)
                        .submissionStatus(ps.getSubmissionStatus().name())
                        .submittedAt(ps.getSubmittedAt())
                        .build());
    }

    @Override
    @Transactional(readOnly = true)
    public OnboardingResponse resumeOnboarding(String parkingGuid) {
        var opt = parkingRepo.findByParkingGuid(parkingGuid);
        if (opt.isEmpty())
            return OnboardingResponse.fail("Draft not found");
        ParkingStation ps = opt.get();

        if (ps.getSubmissionStatus() == ParkingStation.SubmissionStatus.SUBMITTED ||
                ps.getSubmissionStatus() == ParkingStation.SubmissionStatus.UNDER_REVIEW) {
            return OnboardingResponse.fail("Cannot resume a submitted/under_review request");
        }

        // return encrypted payload for client to populate form
        return OnboardingResponse.ok("Draft loaded", ps.getOnboardingDataEncrypted());
    }

    @Override
    @Transactional(readOnly = true)
    public OnboardingStatusResponse getOnboardingStatus(String parkingGuid) {
        var opt = parkingRepo.findByParkingGuid(parkingGuid);
        if (opt.isEmpty())
            return new OnboardingStatusResponse(parkingGuid, "NOT_FOUND", null);
        ParkingStation ps = opt.get();
        String prov = ps.getAssignedProvider() != null ? ps.getAssignedProvider().getProviderCode() : null;
        return new OnboardingStatusResponse(ps.getParkingGuid(), ps.getSubmissionStatus().name(), prov);
    }

    private void saveHistory(ParkingStation ps, OnboardingAction action, String details) {
        OnboardingHistory h = OnboardingHistory.builder()
                .parkingStation(ps)
                .customer(ps.getCustomer())
                .company(ps.getCompany())
                .action(action)
                .actionDetails(details)
                .performedBy(ps.getCustomer() != null ? ps.getCustomer() : null) // adjust as needed
                .build();
        historyRepo.save(h);
    }

    @Override
    public ApiResponse<ApplicantOnboardingResponse> submitApplicantOnboarding(String userGuid,
            ApplicantOnboardingRequest request) {

        User user = userRepo.findByUserGuid(request.getUserGuid())
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Populate user entity
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setAddress1(request.getAddressLineOne());
        user.setAddress2(request.getAddressLineTwo() == null ? "" : request.getAddressLineTwo());
        user.setCity(request.getCity());
        user.setState(request.getState());
        user.setPostalCode(request.getZip());
        user.setCountry(request.getCountry());
        user.setDateOfBirth(request.getDob());
        user.setOwnershipShare(request.getOwnershipShare());
        user.setNationality(request.getNationality());
        user.setPosition(request.getPosition());
        user.setControlProng(request.isControlProng() ? true : false);
        user.setJobTitle(request.getJobTitle());
        user.setLast4(request.getSsn());

        // if ("US".equalsIgnoreCase(request.getCountry())) {
        // user.setLast4(request.getSsn());
        // user.setDocumentType(null);
        // user.setDocumentNumber(null);
        // user.setDocumentExpiry(null);
        // user.setDocumentIssuenceCountry(null);
        // } else {
        // user.setDocumentType(request.getDocumentType());
        // user.setDocumentNumber(request.getDocumentNumber());
        // user.setDocumentExpiry(request.getDocumentExpiry());
        // user.setDocumentIssuenceCountry(request.getDocumentCountry());
        // }

        userRepo.save(user);

        return ResponseBuilder.success("Applicant onboarding submitted successfully",
                "Applicant onboarding process completed",
                ApplicantOnboardingResponse.builder()
                        .userGuid(user.getUserGuid())
                        .userId(user.getUserId())
                        .build());
    }

    @Transactional
    @Override
    public ApiResponse<CompanyOnboardingResponse> submitCompanyOnboarding(
            String userGuid, CompanyOnboardingRequest companyDetails) {

        // Validate user
        User user = userRepo.findByUserGuid(userGuid)
                .orElseThrow(() -> new RuntimeException("User not found for GUID: " + userGuid));

        // Find linked company via mapping
        List<UserCompanyMapping> mappingOpt = mappingRepo.findByUser(user);
        if (mappingOpt.isEmpty()) {
            return ResponseBuilder.error(
                    ResponseCode.COMPANY_NOT_FOUND,
                    "No company mapping found for user",
                    "User must be linked to a company to onboard",
                    HttpStatus.BAD_REQUEST);
        }

        Company company = mappingOpt.get(0).getCompany();

        // Validate input
        if (companyDetails == null || companyDetails.getCompanyName() == null
                || companyDetails.getCompanyName().isEmpty()) {
            return ResponseBuilder.error(
                    ResponseCode.INVALID_INPUT,
                    "Invalid company details",
                    "Company name is required",
                    HttpStatus.BAD_REQUEST);
        }

        // Update fields
        company.setCompanyName(companyDetails.getCompanyName());
        company.setRegisteredAddress(companyDetails.getAddressLineOne());
        company.setCity(companyDetails.getCity());
        company.setState(companyDetails.getState());
        company.setCountryCode(companyDetails.getPhoneCode());
        company.setPostalCode(companyDetails.getZip());
        company.setTaxId(companyDetails.getTaxId());
        company.setBusinessType(companyDetails.getBusinessType());
        company.setIndustry(companyDetails.getIndustry());
        company.setWebsiteUrl(companyDetails.getWebsite());
        company.setContactPhone(companyDetails.getCompanyPhone());
        company.setContactEmail(companyDetails.getEmail());
        company.setNumberOfEmployees(companyDetails.getEmployees());
        company.setAnnualTurnover(companyDetails.getTurnover());

        company.setRegisteredAddress(companyDetails.getAddressLineOne() +
                (companyDetails.getAddressLineTwo() != null ? ", " + companyDetails.getAddressLineTwo() : ""));

        company.setIncorporationCountry(companyDetails.getCountry());
        company.setIndustry(companyDetails.getIndustry());
        company.setBusinessType(companyDetails.getBusinessType());
        company.setNumberOfEmployees(companyDetails.getEmployees());

        company.setIntendedUseOfAccount(companyDetails.getAccountUse());
        company.setExpectedMonthlyVolume(companyDetails.getExpectedMonthlyVolume());
        company.setStatus(Company.CompanyStatus.SUBMITTED);

        if (companyDetails.getFilingDate() != null) {
            company.setVerifiedOn(LocalDate.from(companyDetails.getFilingDate()).atStartOfDay());
        }

        companyRepo.save(company);

        CompanyOnboardingResponse resp = CompanyOnboardingResponse.builder()
                .userGuid(userGuid)
                .companyGuid(company.getCompanyGuid())
                .companyName(company.getCompanyName())
                .companyId(company.getCompanyId())
                .status(company.getStatus().name())
                .build();

        return ResponseBuilder.success(
                "Company onboarding submitted successfully",
                "Company details updated and onboarding submitted",
                resp);
    }

    @Override
    @Transactional
    public ApiResponse<List<StakeholderOnboardingResponse>> onboardStakeholder(
            String userGuid, List<StakeholderOnboardingRequest> requestList) {
        try {
            // 1️⃣ Fetch current user
            User user = userRepo.findByUserGuid(userGuid)
                    .orElseThrow(() -> new IllegalArgumentException("Invalid user GUID: " + userGuid));

            // 2️⃣ Fetch active companies for this user
            List<UserCompanyMapping> activeMappings = mappingRepo.findActiveCompaniesByUserId(user.getUserId());
            if (activeMappings.isEmpty()) {
                throw new IllegalStateException("User is not linked to any active company");
            }

            // 3️⃣ Use the first active company (as per your logic)
            Company company = activeMappings.get(0).getCompany();

            // 4️⃣ Prepare response list
            List<StakeholderOnboardingResponse> responses = new ArrayList<>();

            // 5️⃣ Loop through each stakeholder request
            for (StakeholderOnboardingRequest stakeholder : requestList) {

                StakeholderOnboardingResponse response;

                if (stakeholder.getStakeholderType() == StakeholderOnboardingRequest.StakeholderType.INDIVIDUAL) {
                    response = onboardIndividualStakeholder(stakeholder, company);
                } else if (stakeholder.getStakeholderType() == StakeholderOnboardingRequest.StakeholderType.CORPORATE) {
                    response = onboardCorporateStakeholder(stakeholder, company);
                } else {
                    throw new IllegalArgumentException(
                            "Unsupported stakeholder type: " + stakeholder.getStakeholderType());
                }

                responses.add(response);
            }

            // 6️⃣ Return success response
            return ResponseBuilder.success(
                    "Stakeholders onboarded successfully",
                    "All stakeholders have been processed",
                    responses);

        } catch (IllegalArgumentException ex) {
            return ResponseBuilder.error(
                    ResponseCode.INVALID_INPUT,
                    "Validation error",
                    ex.getMessage(),
                    HttpStatus.BAD_REQUEST);
        } catch (Exception ex) {
            return ResponseBuilder.error(
                    ResponseCode.INTERNAL_SERVER_ERROR,
                    "Unexpected error",
                    "An unexpected error occurred while onboarding stakeholders",
                    HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    private StakeholderOnboardingResponse onboardIndividualStakeholder(
            StakeholderOnboardingRequest request, Company company) {

        // 1️⃣ Try to fetch existing user
        Optional<User> existingUserOpt = userRepo.findByEmailIgnoreCase(request.getEmail());
        User user;

        if (existingUserOpt.isPresent()) {
            // 2️⃣ Update existing user (mark as stakeholder if not already)
            user = existingUserOpt.get();
            user.setFirstName(request.getFirstName());
            user.setLastName(request.getLastName());
            user.setPhoneNumber(request.getPhone());
            user.setCountry(request.getCountry());
            user.setAddress1(request.getAddressLineOne());
            user.setAddress2(request.getAddressLineTwo());
            user.setCity(request.getCity());
            user.setState(request.getState());
            user.setPostalCode(request.getZip());
            user.setOwnershipShare(request.getOwnershipPercentage());
            user.setDateOfBirth(request.getDob() != null ? LocalDate.parse(request.getDob()) : null);
            user.setIsStakeholder(true);
            userRepo.save(user);
        } else {
            // 3️⃣ Create new user marked as stakeholder
            user = User.builder()
                    .userGuid(UUID.randomUUID().toString())
                    .email(request.getEmail())
                    .passwordHash("") // empty — handled in onboarding verification
                    .firstName(request.getFirstName())
                    .lastName(request.getLastName())
                    .phoneNumber(request.getPhone())
                    .country(request.getCountry())
                    .address1(request.getAddressLineOne())
                    .address2(request.getAddressLineTwo())
                    .city(request.getCity())
                    .state(request.getState())
                    .postalCode(request.getZip())
                    .ownershipShare(request.getOwnershipPercentage())
                    .userType(User.UserType.INDIVIDUAL)
                    .status(User.UserStatus.ACTIVE)
                    .dateOfBirth(request.getDob() != null ? LocalDate.parse(request.getDob()) : null)
                    .isStakeholder(true)
                    .build();

            user = userRepo.save(user);
        }

        // 4️⃣ Link user to company if not already linked
        boolean alreadyMapped = mappingRepo.findByUser(user)
                .stream()
                .anyMatch(mapping -> mapping.getCompany().equals(company));

        if (!alreadyMapped) {
            UserCompanyMapping mapping = UserCompanyMapping.builder()
                    .user(user)
                    .company(company)
                    .userRole(UserCompanyMapping.UserRole.VIEWER)
                    .status(UserCompanyMapping.MappingStatus.ACTIVE)
                    .build();
            mappingRepo.save(mapping);
        }

        // 5️⃣ Build response
        return StakeholderOnboardingResponse.builder()
                .stakeholderGuid(user.getUserGuid())
                .stakeholderType("INDIVIDUAL")
                .name(user.getFirstName() + " " + user.getLastName())
                .email(user.getEmail())
                .companyName(company.getCompanyName())
                .status("ACTIVE")
                .build();
    }

    private StakeholderOnboardingResponse onboardCorporateStakeholder(StakeholderOnboardingRequest request,
            Company company) {
        Stakeholder stakeholder = Stakeholder.builder().stakeholderGuid(UUID.randomUUID().toString()).company(company)
                .stakeholderType(Stakeholder.StakeholderType.CORPORATE).corporateName(request.getCompanyName())
                .registrationNumber(request.getRegistrationNumber()).email(request.getEmail())
                .status(Stakeholder.StakeholderStatus.ACTIVE).build();
        stakeholder = stakeholderRepo.save(stakeholder);
        return StakeholderOnboardingResponse.builder().stakeholderGuid(stakeholder.getStakeholderGuid())
                .stakeholderType("CORPORATE").name(stakeholder.getCorporateName()).email(stakeholder.getEmail())
                .companyName(company.getCompanyName()).status("ACTIVE")
                .registrationNumber(stakeholder.getRegistrationNumber()).build();
    }

    /** Save onboarding draft to history */
    private void saveDraftHistory(String userGuid, String eventType, Object data) {
        // OnboardingHistory history = OnboardingHistory.builder()

        // .createdAt(LocalDateTime.now())
        // .build();
        // onboardingHistoryRepository.save(history);
    }

}
