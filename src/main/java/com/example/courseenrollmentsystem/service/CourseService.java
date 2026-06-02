package com.example.courseenrollmentsystem.service;
import com.example.courseenrollmentsystem.dto.CreateCourseRequest;
import com.example.courseenrollmentsystem.dto.CustomResponse;
import com.example.courseenrollmentsystem.entity.Course;
import com.example.courseenrollmentsystem.repository.CourseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CourseService {

    private final CourseRepository courseRepository;

    public CustomResponse createCourse(CreateCourseRequest request) {
        Course course = Course.builder()
                .name(request.getName())
                .capacity(request.getCapacity())
                .minGpa(request.getMinGpa())
                .prerequisiteCourseName(request.getPrerequisiteCourseName())
                .build();

        courseRepository.save(course);

        return new CustomResponse(201, "Course created successfully");
    }
}