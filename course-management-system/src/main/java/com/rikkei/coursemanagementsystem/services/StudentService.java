package com.rikkei.coursemanagementsystem.services;

import com.rikkei.coursemanagementsystem.dto.request.StudentCreateRequest;
import com.rikkei.coursemanagementsystem.models.Student;
import com.rikkei.coursemanagementsystem.repositories.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;

    public void createStudent(StudentCreateRequest request) {

        Student student = new Student();

        student.setName(request.getName());
        student.setEmail(request.getEmail());

        studentRepository.save(student);
    }
}