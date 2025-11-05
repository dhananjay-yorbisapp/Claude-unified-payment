package com.yorbisapp.api.controller;

import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.yorbisapp.dto.enums.ResponseCode;
import com.yorbisapp.dto.requests.LoginRequest;
import com.yorbisapp.dto.requests.UserCreationRequest;
import com.yorbisapp.dto.responses.ApiResponse;
import com.yorbisapp.dto.responses.LoginResponse;
import com.yorbisapp.dto.responses.UserCreationResponse;
import com.yorbisapp.service.LoginService;
import com.yorbisapp.service.UserCreationService;
import com.yorbisapp.service.util.ResponseBuilder;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/user")
public class UserCreation {

    private final Logger logger = LoggerFactory.getLogger(UserCreation.class);
    private final UserCreationService userCreationService;
    private final LoginService loginService;

    public UserCreation(UserCreationService userCreationService,
            LoginService loginService) {
        this.userCreationService = userCreationService;
        this.loginService = loginService;
    }

    @PostMapping("/signup")
    public ApiResponse<UserCreationResponse> signup(@RequestBody UserCreationRequest body){
        logger.info("Received signup request for email: {}", body.getEmail());
        
        return userCreationService.createUser(body);
    }

    /**
     * Login endpoint
     */
    @PostMapping("/login")
    public ApiResponse<LoginResponse> login(
            @Valid @RequestBody LoginRequest payload,
            HttpServletRequest request) {

        String email = payload.getEmail();
        logger.info("Login request received for email={}", email);

        // Input validation (additional guard — DTO has @NotBlank)
        if (email == null || email.isBlank() || payload.getPassword() == null || payload.getPassword().isBlank()) {
            logger.warn("Invalid Input for login request");
            return ResponseBuilder.error(ResponseCode.INVALID_INPUT,
                    "Email and password must be provided",
                    "Missing or blank email/password",
                    HttpStatus.BAD_REQUEST);
        }

        // Account lockout check
        // if (loginAttemptTracker.isBlocked(email)) {
        //     long minutesRemaining = loginAttemptTracker.getBlockTimeRemaining(email);
        //     log.warn("Account locked for email={} remainingMinutes={}", email, minutesRemaining);
        //     return ResponseEntity.status(HttpStatus.TOO_MANY_REQUESTS)
        //             .body(ResponseBuilder.error(ResponseCode.ACCOUNT_LOCKED,
        //                     "Too many failed attempts",
        //                     "Account is temporarily locked. Try again in " + minutesRemaining + " minutes.",
        //                     HttpStatus.TOO_MANY_REQUESTS));
        // }

        // Authenticate
        ApiResponse<LoginResponse> serviceResponse;
        try {
            serviceResponse = loginService.authenticateUser(email, payload.getPassword(), request);

            // On success reset attempts + record metrics
            // if (serviceResponse != null && serviceResponse.getStatus() == HttpStatus.OK.value()) {
            //     //loginAttemptTracker.resetAttempts(email);
            //     metricsLoginService.recordLogin(email);
            // } else {
            //     // record failure
            //     //loginAttemptTracker.recordFailedAttempt(email);
            // }

            return serviceResponse;

        } catch (Exception ex) {
            logger.error("Unexpected error during login for email={}: {}", email, ex.getMessage(), ex);
            //loginAttemptTracker.recordFailedAttempt(email);
            return ResponseBuilder.error(ResponseCode.INTERNAL_SERVER_ERROR,
                    "Internal server error",
                    "An unexpected error occurred. Please try again later.",
                    HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    
}
