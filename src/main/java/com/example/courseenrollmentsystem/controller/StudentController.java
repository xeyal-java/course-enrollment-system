package com.example.courseenrollmentsystem.controller;
import com.example.courseenrollmentsystem.dto.CreateStudentRequest;
import com.example.courseenrollmentsystem.dto.CustomResponse;
import com.example.courseenrollmentsystem.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import static org.springframework.http.HttpStatus.CREATED;

@RestController
@RequestMapping("/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @PostMapping
    @ResponseStatus(CREATED)
    public CustomResponse createStudent(@Valid @RequestBody CreateStudentRequest request) {
        return studentService.createStudent(request);
    }
}
