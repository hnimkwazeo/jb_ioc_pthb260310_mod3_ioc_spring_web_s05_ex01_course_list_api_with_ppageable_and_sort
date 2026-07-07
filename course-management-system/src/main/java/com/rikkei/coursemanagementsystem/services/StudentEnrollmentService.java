package com.rikkei.coursemanagementsystem.services;

import com.rikkei.coursemanagementsystem.models.Course;
import com.rikkei.coursemanagementsystem.models.Student;
import com.rikkei.coursemanagementsystem.models.StudentEnrollment;
import com.rikkei.coursemanagementsystem.repositories.CourseRepository;
import com.rikkei.coursemanagementsystem.repositories.StudentEnrollmentRepository;
import com.rikkei.coursemanagementsystem.repositories.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class StudentEnrollmentService {

    private final StudentRepository studentRepository;

    private final CourseRepository courseRepository;

    private final StudentEnrollmentRepository studentEnrollmentRepository;

    public void enrollStudent(Long studentId, Long courseId) {

        Student student = studentRepository.findById(studentId)
                .orElseThrow(() ->
                        new RuntimeException("Student not found"));

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() ->
                        new RuntimeException("Course not found"));

        StudentEnrollment enrollment = new StudentEnrollment();

        enrollment.setStudent(student);

        enrollment.setCourse(course);

        studentEnrollmentRepository.save(enrollment);
    }
}