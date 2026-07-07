package com.rikkei.coursemanagementsystem.controllers;

import com.rikkei.coursemanagementsystem.common.response.ApiResponse;
import com.rikkei.coursemanagementsystem.dto.request.StudentCreateRequest;
import com.rikkei.coursemanagementsystem.services.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @PostMapping
    public ResponseEntity<ApiResponse<Void>> createStudent(
            @RequestBody StudentCreateRequest request) {

        studentService.createStudent(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.<Void>builder()
                        .success(true)
                        .message("Student created successfully")
                        .status(HttpStatus.CREATED)
                        .data(null)
                        .build());
    }
}