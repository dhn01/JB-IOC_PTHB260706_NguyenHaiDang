package com.example.building.models.dto.wrappers;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApiResponse<T> {
    private boolean success;
    private String message;
    private T data;
    private int httpStatus;

    public static <T> ApiResponse<T> toResponse(boolean success, String message, T data, int httpStatus) {
        return ApiResponse.<T>builder()
                .success(success)
                .message(message)
                .data(data)
                .httpStatus(httpStatus)
                .build();
    }
}
