package com.rikkei.coursemanagementsystem.repositories;

import com.rikkei.coursemanagementsystem.models.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
}