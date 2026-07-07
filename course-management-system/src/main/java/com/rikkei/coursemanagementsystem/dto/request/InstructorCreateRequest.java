package com.rikkei.coursemanagementsystem.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class InstructorCreateRequest {

    private String name;

    private String email;
}