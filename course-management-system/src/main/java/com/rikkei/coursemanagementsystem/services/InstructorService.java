package com.rikkei.coursemanagementsystem.services;

import com.rikkei.coursemanagementsystem.dto.request.InstructorCreateRequest;
import com.rikkei.coursemanagementsystem.models.Instructor;
import com.rikkei.coursemanagementsystem.repositories.InstructorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InstructorService {

    private final InstructorRepository instructorRepository;

    public InstructorService(InstructorRepository instructorRepository) {
        this.instructorRepository = instructorRepository;
    }

    public Instructor findInstructorById(Long id) {

        return instructorRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Instructor not found"));
    }

    public List<Instructor> findAllInstructors() {

        return instructorRepository.findAll();
    }

    public Instructor createInstructor(
            InstructorCreateRequest request
    ) {

        Instructor instructor = new Instructor();

        instructor.setName(request.getName());

        instructor.setEmail(request.getEmail());

        return instructorRepository.save(instructor);
    }
}