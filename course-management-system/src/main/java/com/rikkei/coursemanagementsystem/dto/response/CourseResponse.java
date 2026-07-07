package com.rikkei.coursemanagementsystem.dto.response;

import com.rikkei.coursemanagementsystem.enums.CourseStatus;
import lombok.*;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CourseResponse {
    private Long id;
    private String title;
    private CourseStatus status;
    private String instructorName;
    private int studentCount;
}
