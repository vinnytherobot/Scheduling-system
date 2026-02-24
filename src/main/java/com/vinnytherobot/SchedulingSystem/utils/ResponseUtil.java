package com.vinnytherobot.SchedulingSystem.utils;

import com.vinnytherobot.SchedulingSystem.dto.ApiResponse;
import org.springframework.http.ResponseEntity;

public class ResponseUtil {

    public static <T> ResponseEntity<ApiResponse<T>> success(T data, String message) {

        ApiResponse<T> response = ApiResponse.<T>builder()
                .success(true)
                .status(200)
                .message(message)
                .data(data)
                .build();

        return ResponseEntity.ok(response);
    }

    public static <T> ResponseEntity<ApiResponse<T>> error(T data, String message, int status) {

        ApiResponse<T> response = ApiResponse.<T>builder()
                .data(data)
                .success(false)
                .status(status)
                .message(message)
                .build();

        return ResponseEntity.status(status).body(response);
    }
}