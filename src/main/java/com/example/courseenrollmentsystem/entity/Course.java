package com.example.courseenrollmentsystem.entity;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;

@Entity
@Table(name = "course")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private Integer capacity;

    @Column(name = "min_gpa")
    private BigDecimal minGpa;

    @Column(name = "prerequisite_course_name")
    private String prerequisiteCourseName;
}
