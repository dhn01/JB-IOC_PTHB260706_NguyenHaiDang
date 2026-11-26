package com.example.building.exceptions;

public class BuildingAlreadyDoneException extends RuntimeException {
    public BuildingAlreadyDoneException(String message) {
        super(message);
    }
}
