package com.example.demo.dto;

import com.example.demo.model.Course;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EnrollmentDetail {
    private Long id;
    private String studentName;
    private Course course;
}
