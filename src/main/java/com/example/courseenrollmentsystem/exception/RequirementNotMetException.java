package com.example.courseenrollmentsystem.exception;

public class RequirementNotMetException extends RuntimeException {
    public RequirementNotMetException(String message) {
        super(message);
    }
}
