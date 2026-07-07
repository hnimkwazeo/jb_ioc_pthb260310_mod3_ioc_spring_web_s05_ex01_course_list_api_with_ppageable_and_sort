package com.rikkei.coursemanagementsystem.controllers;

import com.rikkei.coursemanagementsystem.common.response.ApiResponse;
import com.rikkei.coursemanagementsystem.dto.request.StudentEnrollmentRequest;
import com.rikkei.coursemanagementsystem.services.StudentEnrollmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/student-enrollments")
@RequiredArgsConstructor
public class StudentEnrollmentController {

    private final StudentEnrollmentService studentEnrollmentService;

    @PostMapping
    public ResponseEntity<ApiResponse<Void>> enrollStudent(
            @RequestBody StudentEnrollmentRequest request) {

        studentEnrollmentService.enrollStudent(
                request.getStudentId(),
                request.getCourseId()
        );

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.<Void>builder()
                        .success(true)
                        .message("Student enrolled successfully")
                        .status(HttpStatus.CREATED)
                        .data(null)
                        .build());
    }
}