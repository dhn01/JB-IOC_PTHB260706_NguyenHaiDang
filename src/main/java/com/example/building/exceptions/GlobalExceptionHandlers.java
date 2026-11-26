package com.example.building.exceptions;

import com.example.building.models.dto.wrappers.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandlers {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach((error) -> {
            errors.put(error.getField(), error.getDefaultMessage());
        });
        return ResponseEntity.badRequest().body(
                ApiResponse.toResponse(false, "Data fail", errors, HttpStatus.BAD_REQUEST.value())
        );
    }

    @ExceptionHandler(HttpNotFoundException.class)
    public ResponseEntity<?> handleHttpNotFoundException(HttpNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                ApiResponse.toResponse(false, "Not found", ex.getMessage(), HttpStatus.NOT_FOUND.value())
        );
    }

    @ExceptionHandler(BuildingAlreadyDoneException.class)
    public ResponseEntity<?> handleBuildingAlreadyDoneException(BuildingAlreadyDoneException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(
                ApiResponse.toResponse(false, "Building done already", ex.getMessage(), HttpStatus.CONFLICT.value())
        );
    }

    @ExceptionHandler(BuildingAlreadyExistException.class)
    public ResponseEntity<?> handleBuildingAlreadyExistException(BuildingAlreadyExistException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(
                ApiResponse.toResponse(false, "Building already exist", ex.getMessage(), HttpStatus.CONFLICT.value())
        );
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> handleException(Exception ex) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
    }
}
