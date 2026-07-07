package com.rikkei.coursemanagementsystem.repositories;

import com.rikkei.coursemanagementsystem.models.StudentEnrollment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentEnrollmentRepository
        extends JpaRepository<StudentEnrollment, Long> {
}