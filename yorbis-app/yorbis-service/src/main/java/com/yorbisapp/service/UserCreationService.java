package com.yorbisapp.service;

import org.springframework.stereotype.Service;

import com.yorbisapp.dto.requests.UserCreationRequest;
import com.yorbisapp.dto.responses.ApiResponse;
import com.yorbisapp.dto.responses.UserCreationResponse;

@Service
public interface UserCreationService {

    ApiResponse<UserCreationResponse> createUser(UserCreationRequest request);
    
} 
