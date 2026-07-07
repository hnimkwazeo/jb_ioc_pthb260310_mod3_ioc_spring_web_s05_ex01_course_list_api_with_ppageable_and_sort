package com.rikkei.coursemanagementsystem.services;

import com.rikkei.coursemanagementsystem.dto.request.CourseCreateRequest;
import com.rikkei.coursemanagementsystem.dto.request.CourseUpdateRequest;
import com.rikkei.coursemanagementsystem.dto.response.CourseResponse;
import com.rikkei.coursemanagementsystem.models.Course;
import com.rikkei.coursemanagementsystem.models.Instructor;
import com.rikkei.coursemanagementsystem.repositories.CourseRepository;
import com.rikkei.coursemanagementsystem.repositories.InstructorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseService {

    private final CourseRepository courseRepository;

    private final InstructorRepository instructorRepository;

    public void createCourse(CourseCreateRequest request) {

        Instructor instructor = instructorRepository.findById(request.getInstructorId())
                .orElseThrow(() ->
                        new RuntimeException("Instructor not found"));

        Course course = new Course();

        course.setTitle(request.getTitle());
        course.setStatus(request.getStatus());
        course.setInstructor(instructor);

        courseRepository.save(course);
    }

    public void updateCourse(Long id, CourseUpdateRequest request) {

        Course course = courseRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Course not found"));

        Instructor instructor = instructorRepository.findById(request.getInstructorId())
                .orElseThrow(() ->
                        new RuntimeException("Instructor not found"));

        course.setTitle(request.getTitle());
        course.setStatus(request.getStatus());
        course.setInstructor(instructor);

        courseRepository.save(course);
    }

    private CourseResponse toResponse (Course course)
    {
        CourseResponse courseResponse = new CourseResponse();
        courseResponse.setId(course.getId());
        courseResponse.setStatus(course.getStatus());
        courseResponse.setTitle(course.getTitle());
        courseResponse.setInstructorName(course.getInstructor().getName());
        courseResponse.setStudentCount(course.getEnrollments().size());

        return courseResponse;

    }

    public List<CourseResponse> getCourse()
    {
        List<Course> courses = courseRepository.findAll();

        return courses.stream().map(this::toResponse).toList();
    }

    public Page<CourseResponse> getPagedCourses(
            int page,
            int size,
            String sortBy,
            Sort.Direction direction
    )
    {
        if(page<0)
        {
            page = 0;
        }

        if(sortBy == null || sortBy.isBlank())
        {
            sortBy = "id";
        }
            Sort sort = Sort.by(direction,sortBy);

        Pageable pageable = PageRequest.of(page,size,sort);

        Page<Course> coursePage = courseRepository.findAll(pageable);

        return coursePage.map(this::toResponse);


    }

}