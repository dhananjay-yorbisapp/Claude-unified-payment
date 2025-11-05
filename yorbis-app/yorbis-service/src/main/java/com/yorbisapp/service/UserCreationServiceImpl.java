package com.yorbisapp.service;

import java.time.LocalDateTime;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.yorbisapp.dto.enums.ResponseCode;
import com.yorbisapp.dto.requests.UserCreationRequest;
import com.yorbisapp.dto.responses.ApiResponse;
import com.yorbisapp.dto.responses.UserCreationResponse;
import com.yorbisapp.entity.CoreEntities.Company;
import com.yorbisapp.entity.CoreEntities.User;
import com.yorbisapp.entity.CoreEntities.UserCompanyMapping;
import com.yorbisapp.entity.CoreEntities.User.UserType;
import com.yorbisapp.entity.Notifications.Notification;
import com.yorbisapp.repository.CoreEntities.CompanyRepository;
import com.yorbisapp.repository.CoreEntities.UserCompanyMappingRepository;
import com.yorbisapp.repository.CoreEntities.UserRepository;
import com.yorbisapp.repository.Notifications.NotificationRepository;
import com.yorbisapp.service.util.ResponseBuilder;

import dev.samstevens.totp.exceptions.QrGenerationException;
import dev.samstevens.totp.qr.QrData;
import dev.samstevens.totp.qr.ZxingPngQrGenerator;
import dev.samstevens.totp.secret.DefaultSecretGenerator;
import jakarta.transaction.Transactional;

@Service
public class UserCreationServiceImpl implements UserCreationService {

    private final Logger logger = LoggerFactory.getLogger(UserCreationServiceImpl.class.getName());
    private final UserRepository userRepository;
    private final CompanyRepository companyRepo;
    private final UserCompanyMappingRepository mappingRepo;
    private final NotificationRepository notificationRepository;


    //private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
   
    public UserCreationServiceImpl(UserRepository userRepository,
            CompanyRepository companyRepo,
            UserCompanyMappingRepository mappingRepo,
            NotificationRepository notificationRepository) {
        this.userRepository = userRepository;
        this.companyRepo = companyRepo;
        this.mappingRepo = mappingRepo;
        this.notificationRepository = notificationRepository;
    }

    @Transactional
    @Override
    public ApiResponse<UserCreationResponse> createUser(UserCreationRequest payload) {
        logger.info("Creating user with email: {}", payload.getEmail());

        String email = payload.getEmail();

        // 1️⃣ Check if email already exists
        if (userRepository.existsByEmailIgnoreCase(email)) {
            logger.warn("Email already exists: {}", email);
            return ResponseBuilder.error(
                    ResponseCode.USER_EXISTS,
                    "Email already exists",
                    "This email is already registered. Try signing in or use another email.",
                    HttpStatus.CONFLICT
            );
        }

        try {
            // 2️⃣ Create user entity
            String userGuid = UUID.randomUUID().toString();
            String secret = new DefaultSecretGenerator().generate();

            User user = User.builder()
                    .firstName(payload.getFirstName())
                    .lastName(payload.getLastName())
                    .email(email)
                    .phoneNumber(payload.getPhoneCode() + " " + payload.getPhone())
                    .passwordHash(payload.getPassword())
                    .userType(UserType.CORPORATE)
                    .userGuid(userGuid)
                    .mfaSecretEncrypted(secret)
                    .build();

            userRepository.save(user);

            // 3️⃣ Create default company (status: DRAFT)
            Company company = Company.builder()
                    .companyName(payload.getFirstName() + " " + payload.getLastName() + "'s Company")
                    .status(Company.CompanyStatus.DRAFT)
                    .companyGuid(UUID.randomUUID().toString())
                    .createdByUser(user)
                    .build();
            companyRepo.save(company);

            // 4️⃣ Create mapping (ADMIN role)
            UserCompanyMapping mapping = UserCompanyMapping.builder()
                    .user(user)
                    .company(company)
                    .userRole(UserCompanyMapping.UserRole.ADMIN)
                    .status(UserCompanyMapping.MappingStatus.ACTIVE)
                    .build();
            mappingRepo.save(mapping);

            // 5️⃣ Save notification
            Notification notification = Notification.builder()
                    .notificationGuid(UUID.randomUUID().toString())
                    .user(user)
                    .company(company)
                    .notificationType(Notification.NotificationType.INFO)
                    .title("Welcome to Yorbis!")
                    .message("Your account has been successfully created. Please verify your email to get started.")
                    .priority(Notification.Priority.HIGH)
                    .createdAt(LocalDateTime.now())
                    .build();
            notificationRepository.save(notification);

            // 6️⃣ Prepare email merge fields
            Map<String, String> mergeFields = new HashMap<>();
            mergeFields.put("FNAME", user.getFirstName());
            mergeFields.put("TONAME", user.getFirstName() + " " + user.getLastName());
            mergeFields.put("TOEMAIL", user.getEmail());
            mergeFields.put("GUID", user.getUserGuid());

           // emailService.sendTransactionalMessage(user.getEmail(), "Welcome to Yorbis", mergeFields);
           // emailService.sendTransactionalMessage(user.getEmail(), "Email Verification", mergeFields);

            // 7️⃣ Generate QR Code for TOTP
            String qrBase64 = null;
            try {
                QrData qrData = new QrData.Builder()
                        .label(user.getEmail())
                        .secret(secret)
                        .issuer("Yorbis")
                        .build();

                byte[] image = new ZxingPngQrGenerator().generate(qrData);
                qrBase64 = "data:image/png;base64," + Base64.getEncoder().encodeToString(image);
                logger.info("QR code generated successfully for user: {}", email);
            } catch (QrGenerationException e) {
                logger.error("QR code generation failed for user {}: {}", email, e.getMessage());
            }

            // 8️⃣ Prepare response data
            UserCreationResponse responseData = UserCreationResponse.builder()
                    .userGuid(user.getUserGuid())
                    .companyGuid(company.getCompanyGuid())
                    .qrCode(qrBase64)
                    .build();

            return ResponseBuilder.success(
                    "User created successfully",
                    "The user account has been created successfully.",
                    responseData
            );

        } catch (Exception e) {
            logger.error("Error creating user: {}", e.getMessage(), e);
            return ResponseBuilder.error(
                    ResponseCode.USER_CREATION_FAILED,
                    "User creation failed",
                    "An unexpected error occurred while creating the user. Please try again later.",
                    HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }
}
