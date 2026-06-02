package com.example.courseenrollmentsystem.service;

import com.example.courseenrollmentsystem.dto.CreateStudentRequest;
import com.example.courseenrollmentsystem.dto.CustomResponse;
import com.example.courseenrollmentsystem.entity.Student;
import com.example.courseenrollmentsystem.exception.ConflictException;
import com.example.courseenrollmentsystem.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;
    private final PasswordEncoder passwordEncoder;

    public CustomResponse createStudent(CreateStudentRequest request) {
        if (studentRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new ConflictException("Email already exists");
        }
        Student student = Student.builder()
                .name(request.getName())
                .surname(request.getSurname())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .gpa(request.getGpa())
                .build();

        studentRepository.save(student);

        return new CustomResponse(201, "Student created successfully");
    }
}