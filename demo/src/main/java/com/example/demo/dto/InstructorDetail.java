package com.example.demo.dto;

import com.example.demo.model.Course;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class InstructorDetail {
    private Long id;
    private String name;
    private String email;
    private List<Course> courses;
}
