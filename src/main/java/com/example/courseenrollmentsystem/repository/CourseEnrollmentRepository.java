package com.example.courseenrollmentsystem.repository;

import com.example.courseenrollmentsystem.entity.CourseEnrollment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseEnrollmentRepository extends JpaRepository<CourseEnrollment, Long> {
    boolean existsByStudentIdAndCourseId(Long studentId, Long courseId);
}
