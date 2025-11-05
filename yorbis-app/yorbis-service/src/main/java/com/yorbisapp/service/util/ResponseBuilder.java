package com.yorbisapp.service.util;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;

import com.yorbisapp.dto.enums.ResponseCode;
import com.yorbisapp.dto.responses.ApiResponse;

public class ResponseBuilder {
    public static <T> ApiResponse<T> success(String message, String description,T data) {
        return ApiResponse.<T>builder()
                .code(ResponseCode.SUCCESS.name())
                .message(message)
                .description("Operation completed successfully")
                .status(HttpStatus.OK.value())
                .data(data)
                .timestamp(LocalDateTime.now())
                .build();
    }

    public static <T> ApiResponse<T> error(ResponseCode code, String message, String description, HttpStatus status) {
        return ApiResponse.<T>builder()
                .code(code.name())
                .message(message)
                .description(description)
                .status(status.value())
                .timestamp(LocalDateTime.now())
                .build();
    }
}