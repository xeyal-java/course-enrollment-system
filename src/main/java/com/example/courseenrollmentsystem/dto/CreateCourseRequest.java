package com.example.courseenrollmentsystem.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class CreateCourseRequest {
    @NotBlank(message = "Course name cannot be blank")
    private String name;

    @NotNull(message = "Capacity cannot be null")
    private Integer capacity;

    @NotNull(message = "Min GPA cannot be null")
    private BigDecimal minGpa;

    private String prerequisiteCourseName;
}
