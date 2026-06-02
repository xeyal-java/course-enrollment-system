package com.example.courseenrollmentsystem.entity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "student_course_result")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StudentCourseResult {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id")
    private Student student;

    @Column(name = "course_name")
    private String courseName;

    private String grade;
    private Boolean passed;
}
