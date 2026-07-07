package com.rikkei.coursemanagementsystem.repositories;

import com.rikkei.coursemanagementsystem.models.Instructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InstructorRepository extends JpaRepository<Instructor, Long> {
}