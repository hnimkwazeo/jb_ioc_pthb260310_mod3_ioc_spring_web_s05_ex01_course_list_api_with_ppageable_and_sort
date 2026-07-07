package com.rikkei.coursemanagementsystem.controllers;

import com.rikkei.coursemanagementsystem.common.response.ApiResponse;
import com.rikkei.coursemanagementsystem.dto.request.CourseCreateRequest;
import com.rikkei.coursemanagementsystem.dto.request.CourseUpdateRequest;
import com.rikkei.coursemanagementsystem.dto.response.CourseResponse;
import com.rikkei.coursemanagementsystem.models.Course;
import com.rikkei.coursemanagementsystem.services.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;

    @GetMapping
    public ResponseEntity<ApiResponse<Page<CourseResponse>>> getPageCourses(
            @RequestParam(defaultValue = "0")
            int page,
            @RequestParam(defaultValue = "10")
            int size,
            @RequestParam(required = false)
            String sortBy,
            @RequestParam(defaultValue = "DESC")
            Sort.Direction direction
    ) {
        Page<CourseResponse> course
                = courseService.getPagedCourses(page, size, sortBy, direction);

        ApiResponse<Page<CourseResponse>> response =
                ApiResponse.<Page<CourseResponse>>builder()
                        .success(true)
                        .message("Success")
                        .status(HttpStatus.OK)
                        .data(course)
                        .build();

        return ResponseEntity.ok(response);

    }

    @PostMapping
    public ResponseEntity<ApiResponse<Void>> createCourse(
            @RequestBody CourseCreateRequest request) {

        courseService.createCourse(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.<Void>builder()
                        .success(true)
                        .message("Course created successfully")
                        .status(HttpStatus.CREATED)
                        .data(null)
                        .build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> updateCourse(
            @PathVariable Long id,
            @RequestBody CourseUpdateRequest request) {

        courseService.updateCourse(id, request);

        return ResponseEntity.ok(
                ApiResponse.<Void>builder()
                        .success(true)
                        .message("Course updated successfully")
                        .status(HttpStatus.OK)
                        .data(null)
                        .build()
        );
    }
}