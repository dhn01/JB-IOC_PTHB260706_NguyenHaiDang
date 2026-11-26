package com.example.building.exceptions;

public class BuildingAlreadyExistException extends RuntimeException {
    public BuildingAlreadyExistException(String message) {
        super(message);
    }
}
