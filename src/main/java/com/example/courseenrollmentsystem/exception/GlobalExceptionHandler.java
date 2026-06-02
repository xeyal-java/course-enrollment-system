package com.example.courseenrollmentsystem.exception;
import com.example.courseenrollmentsystem.dto.CustomResponse;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import static org.springframework.http.HttpStatus.*;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(InvalidCredentialsException.class)
    @ResponseStatus(UNAUTHORIZED)
    public CustomResponse handleInvalidCredentials(InvalidCredentialsException ex) {
        return new CustomResponse(401, ex.getMessage());
    }

    @ExceptionHandler(RequirementNotMetException.class)
    @ResponseStatus(FORBIDDEN)
    public CustomResponse handleRequirementNotMet(RequirementNotMetException ex) {
        return new CustomResponse(403, ex.getMessage());
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    @ResponseStatus(NOT_FOUND)
    public CustomResponse handleResourceNotFound(ResourceNotFoundException ex) {
        return new CustomResponse(404, ex.getMessage());
    }

    @ExceptionHandler(ConflictException.class)
    @ResponseStatus(CONFLICT)
    public CustomResponse handleConflict(ConflictException ex) {
        return new CustomResponse(409, ex.getMessage());
    }
}
