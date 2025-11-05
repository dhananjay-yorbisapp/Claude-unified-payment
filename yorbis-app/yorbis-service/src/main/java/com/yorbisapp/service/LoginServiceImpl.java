package com.yorbisapp.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import jakarta.servlet.http.HttpServletRequest;

import java.time.LocalDateTime;
import java.util.Base64;

import com.google.zxing.qrcode.decoder.*;
import com.google.zxing.qrcode.encoder.QRCode;
import com.yorbisapp.dto.enums.ResponseCode;
import com.yorbisapp.dto.responses.ApiResponse;
import com.yorbisapp.dto.responses.LoginResponse;
import com.yorbisapp.entity.CoreEntities.User;
import com.yorbisapp.repository.CoreEntities.CompanyRepository;
import com.yorbisapp.repository.CoreEntities.UserRepository;
import com.yorbisapp.service.util.ResponseBuilder;

import dev.samstevens.totp.exceptions.QrGenerationException;
import dev.samstevens.totp.qr.QrData;
import dev.samstevens.totp.qr.ZxingPngQrGenerator;
import dev.samstevens.totp.secret.DefaultSecretGenerator;

@Service
// @RequiredArgsConstructor
public class LoginServiceImpl implements LoginService {

    private final UserRepository userRepository;
    private final CompanyRepository companyRepository;
    // private final PasswordEncoder passwordEncoder;

    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(LoginServiceImpl.class);

    public LoginServiceImpl(UserRepository userRepository,
            CompanyRepository companyRepository
    // PasswordEncoder passwordEncoder
    ) {
        this.userRepository = userRepository;
        this.companyRepository = companyRepository;
        // this.passwordEncoder = passwordEncoder;
    }

    // If you have a repository method to update auth seed:
    // void updateAuthSeedByUserGuid(String userGuid, String secret);
    // provide it in UserRepository.

    @Override
    @Transactional(readOnly = true)
    public ApiResponse<LoginResponse> authenticateUser(String email, String password, HttpServletRequest request) {
        log.debug("Authenticate user {}", email);

        var userOpt = userRepository.findByEmailIgnoreCase(email);
        if (userOpt.isEmpty()) {
            log.warn("User not found {}", email);
            return ResponseBuilder.error(ResponseCode.USER_NOT_FOUND,
                    "User not found",
                    "No user exists with the provided email",
                    HttpStatus.NOT_FOUND);
        }

        User user = userOpt.get();

        // Validate company link (if applicable)
        if (user.getCompanyMappings() == null || user.getCompanyMappings().isEmpty()) {
            log.warn("No company mapping for user {}", email);
            return ResponseBuilder.error(ResponseCode.COMPANY_NOT_FOUND,
                    "Company not found",
                    "No company is associated with this user",
                    HttpStatus.NOT_FOUND);
        }

        // Email verification check
        // Boolean isEmailVerified = user.getIsEmailVerified();
        // if (isEmailVerified == null || !isEmailVerified) {
        //     log.warn("Email not verified for {}", email);
        //     return ResponseBuilder.error(ResponseCode.EMAIL_NOT_VERIFIED,
        //             "Email not verified",
        //             "Please verify your emacdil before logging in",
        //             HttpStatus.UNAUTHORIZED);
        // }

        // Password check
        if (!user.getPasswordHash().equals(password)) { // Replace with hashed password check
            log.warn("Invalid password for {}", email);
            return ResponseBuilder.error(ResponseCode.INVALID_CREDENTIALS,
                    "Invalid credentials",
                    "Invalid email or password",
                    HttpStatus.UNAUTHORIZED);
        }

        try {
            LoginResponse dto = new LoginResponse();
            dto.setUserGuid(user.getUserGuid());
            dto.setFirstName(user.getFirstName());
            dto.setLastName(user.getLastName());
            dto.setEmail(user.getEmail());
            dto.setMfaToken(user.getMfaEnabled() != null && user.getMfaEnabled());
            dto.setCompanyGuid(user.getCompanyMappings().get(0).getCompany().getCompanyGuid());
            
            // If MFA is disabled, create a new auth seed & QR and persist
            Boolean mfaEnabled = user.getMfaEnabled();
            if (mfaEnabled == null || !mfaEnabled) {
                String newSecret = new DefaultSecretGenerator().generate();
                String qrBase64 = null;
                try {
                    QrData qrData = new QrData.Builder()
                            .label(user.getEmail())
                            .secret(newSecret)
                            .issuer("Yorbis")
                            .build();

                    byte[] image = new ZxingPngQrGenerator().generate(qrData);
                    qrBase64 = "data:image/png;base64," + Base64.getEncoder().encodeToString(image);
                    dto.setQrCode(qrBase64);

                    // Persist secret to user (repository method must exist)
                    updateMfaSecret(user.getUserGuid(), newSecret);

                    log.info("QR code generated successfully for user: {}", email);
                } catch (QrGenerationException e) {
                    log.error("QR code generation failed for user {}: {}", email, e.getMessage());
                }

            }

            return ResponseBuilder.success(
                    "Login successful",
                    "User authenticated successfully",
                    dto
            );

        } catch (Exception ex) {
            log.error("Error building login response for {}: {}", email, ex.getMessage(), ex);
            return ResponseBuilder.error(ResponseCode.LOGIN_ERROR,
                    "Login failed",
                    "An error occurred while processing login: " + ex.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @Transactional
    public void updateMfaSecret(String userGuid, String newSecret) {
        User user = userRepository.findByUserGuid(userGuid)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Set the new MFA secret
        user.setMfaSecretEncrypted(newSecret);

        // Set updatedAt to current time
        user.setUpdatedAt(LocalDateTime.now());

        // JPA will automatically save changes at the end of the transaction
    }
}
