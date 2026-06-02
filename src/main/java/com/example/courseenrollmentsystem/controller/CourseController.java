package com.example.courseenrollmentsystem.controller;
import com.example.courseenrollmentsystem.dto.CreateCourseRequest;
import com.example.courseenrollmentsystem.dto.CustomResponse;
import com.example.courseenrollmentsystem.dto.EnrollRequest;
import com.example.courseenrollmentsystem.service.CourseService;
import com.example.courseenrollmentsystem.service.EnrollmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import static org.springframework.http.HttpStatus.CREATED;

@RestController
@RequestMapping("/courses")
@RequiredArgsConstructor
public class CourseController {

    private final EnrollmentService enrollmentService;
    private final CourseService courseService;

    @PostMapping("/{courseId}/enroll")
    public CustomResponse enroll(@PathVariable Long courseId, @Valid @RequestBody EnrollRequest request) {
        return enrollmentService.enroll(courseId, request);
    }

    @PostMapping
    @ResponseStatus(CREATED)
    public CustomResponse createCourse(@Valid @RequestBody CreateCourseRequest request) {
        return courseService.createCourse(request);
    }
}
