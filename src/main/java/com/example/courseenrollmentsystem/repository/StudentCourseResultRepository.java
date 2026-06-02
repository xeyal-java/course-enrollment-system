package com.example.courseenrollmentsystem.repository;

import com.example.courseenrollmentsystem.entity.StudentCourseResult;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentCourseResultRepository extends JpaRepository<StudentCourseResult, Long> {
    boolean existsByStudentIdAndCourseNameAndPassedTrue(Long studentId, String courseName);
}
