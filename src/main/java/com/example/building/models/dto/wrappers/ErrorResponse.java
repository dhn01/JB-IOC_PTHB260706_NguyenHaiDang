package com.example.building.models.dto.wrappers;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ErrorResponse<T> {
    private boolean success;
    private String message;
    private T errors;
    private int httpStatus;


}
