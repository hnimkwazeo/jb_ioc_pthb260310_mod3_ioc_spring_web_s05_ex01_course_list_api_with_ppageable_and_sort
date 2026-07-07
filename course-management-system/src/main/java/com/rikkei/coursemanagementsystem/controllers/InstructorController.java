package com.rikkei.coursemanagementsystem.controllers;

import com.rikkei.coursemanagementsystem.common.response.ApiResponse;
import com.rikkei.coursemanagementsystem.dto.request.InstructorCreateRequest;
import com.rikkei.coursemanagementsystem.services.InstructorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/instructors")
@RequiredArgsConstructor
public class InstructorController {

    private final InstructorService instructorService;

    @PostMapping
    public ResponseEntity<ApiResponse<Void>> createInstructor(
            @RequestBody InstructorCreateRequest request) {

        instructorService.createInstructor(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.<Void>builder()
                        .success(true)
                        .message("Instructor created successfully")
                        .status(HttpStatus.CREATED)
                        .data(null)
                        .build());
    }
}