package com.yorbisapp.service;


import com.yorbisapp.dto.responses.ApiResponse;
import com.yorbisapp.dto.responses.LoginResponse;

import jakarta.servlet.http.HttpServletRequest;

public interface LoginService {
    ApiResponse<LoginResponse> authenticateUser(String email, String password, HttpServletRequest request);
}

