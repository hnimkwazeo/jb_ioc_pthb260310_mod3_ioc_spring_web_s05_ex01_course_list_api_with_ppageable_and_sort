package com.rikkei.coursemanagementsystem.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StudentEnrollmentRequest {

    private Long studentId;

    private Long courseId;

}