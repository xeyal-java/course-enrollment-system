package com.example.courseenrollmentsystem.dto;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class EnrollRequest {

    @NotBlank(message = "Email cannot be empty")
    @Email(message = "A valid email format must be provided")
    private String email;

    @NotBlank(message = "Password cannot be empty")
    private String password;
}
