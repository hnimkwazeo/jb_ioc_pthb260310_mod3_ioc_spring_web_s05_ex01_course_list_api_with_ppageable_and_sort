package com.rikkei.coursemanagementsystem.dto.request;

import com.rikkei.coursemanagementsystem.enums.CourseStatus;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CourseUpdateRequest {

    private String title;

    private CourseStatus status;

    private Long instructorId;

}