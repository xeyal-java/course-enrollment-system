package com.example.courseenrollmentsystem.service;

import com.example.courseenrollmentsystem.dto.CustomResponse;
import com.example.courseenrollmentsystem.dto.EnrollRequest;
import com.example.courseenrollmentsystem.entity.Course;
import com.example.courseenrollmentsystem.entity.CourseEnrollment;
import com.example.courseenrollmentsystem.entity.Student;
import com.example.courseenrollmentsystem.exception.ConflictException;
import com.example.courseenrollmentsystem.exception.InvalidCredentialsException;
import com.example.courseenrollmentsystem.exception.RequirementNotMetException;
import com.example.courseenrollmentsystem.exception.ResourceNotFoundException;
import com.example.courseenrollmentsystem.repository.CourseEnrollmentRepository;
import com.example.courseenrollmentsystem.repository.CourseRepository;
import com.example.courseenrollmentsystem.repository.StudentCourseResultRepository;
import com.example.courseenrollmentsystem.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class EnrollmentService {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final CourseEnrollmentRepository enrollmentRepository;
    private final StudentCourseResultRepository resultRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public CustomResponse enroll(Long courseId, EnrollRequest request) {
        Student student = getStudentAndVerifyPassword(request.getEmail(), request.getPassword());
        Course course = getLockedCourseById(courseId);

        validateEnrollmentRules(student, course);
        executeEnrollmentTransaction(student, course);

        return new CustomResponse(200, "Enrollment successful");
    }

    private Student getStudentAndVerifyPassword(String email, String rawPassword) {
        Student student = studentRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Student or course not found"));

        if (!passwordEncoder.matches(rawPassword, student.getPassword())) {
            throw new InvalidCredentialsException("Invalid credentials");
        }
        return student;
    }

    private Course getLockedCourseById(Long courseId) {
        return courseRepository.findByIdForUpdate(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Student or course not found"));
    }

    private void validateEnrollmentRules(Student student, Course course) {
        checkGpaRequirement(student, course);
        checkPrerequisiteRequirement(student, course);
        checkEnrollmentConflict(student, course);
        checkCapacity(course);
    }

    private void checkGpaRequirement(Student student, Course course) {
        if (student.getGpa().compareTo(course.getMinGpa()) < 0) {
            throw new RequirementNotMetException("GPA requirement not met");
        }
    }

    private void checkPrerequisiteRequirement(Student student, Course course) {
        String prereq = course.getPrerequisiteCourseName();
        if (prereq != null && !prereq.isBlank()) {
            boolean passed = resultRepository.existsByStudentIdAndCourseNameAndPassedTrue(
                    student.getId(), prereq
            );
            if (!passed) {
                throw new RequirementNotMetException("Prerequisite requirement not met");
            }
        }
    }

    private void checkEnrollmentConflict(Student student, Course course) {
        if (enrollmentRepository.existsByStudentIdAndCourseId(student.getId(), course.getId())) {
            throw new ConflictException("Already enrolled");
        }
    }

    private void checkCapacity(Course course) {
        if (course.getCapacity() <= 0) {
            throw new ConflictException("Course is full");
        }
    }

    private void executeEnrollmentTransaction(Student student, Course course) {
        course.setCapacity(course.getCapacity() - 1);
        courseRepository.save(course);

        CourseEnrollment enrollment = CourseEnrollment.builder()
                .student(student)
                .course(course)
                .enrollmentCode(UUID.randomUUID().toString())
                .status("SUCCESS")
                .createdAt(LocalDateTime.now())
                .build();

        enrollmentRepository.save(enrollment);
    }
}