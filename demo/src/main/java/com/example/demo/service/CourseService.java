package com.example.demo.service;

import com.example.demo.model.Course;
import com.example.demo.model.Instructor;
import com.example.demo.repository.CourseRepository;
import com.example.demo.repository.InstructorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {
    private final CourseRepository courseRepository;
    private final InstructorRepository instructorRepository;

    @Autowired
    public CourseService(CourseRepository courseRepository, InstructorRepository instructorRepository) {
        this.courseRepository = courseRepository;
        this.instructorRepository = instructorRepository;
    }

    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    public Course getCourseById(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found with ID: " + id));
    }

    public Course createCourse(Course course) {
        if (course.getInstructorId() != null) {
            Instructor instructor = instructorRepository.findById(course.getInstructorId())
                    .orElseThrow(() -> new RuntimeException("Instructor not found with ID: " + course.getInstructorId()));
            course.setInstructor(instructor);
        }
        return courseRepository.save(course);
    }

    public Course updateCourse(Long id, Course course) {
        Course existing = getCourseById(id);
        existing.setTitle(course.getTitle());
        existing.setStatus(course.getStatus());
        if (course.getInstructorId() != null) {
            Instructor instructor = instructorRepository.findById(course.getInstructorId())
                    .orElseThrow(() -> new RuntimeException("Instructor not found with ID: " + course.getInstructorId()));
            existing.setInstructor(instructor);
        }
        return courseRepository.save(existing);
    }

    public Course deleteCourseById(Long id) {
        Course existing = getCourseById(id);
        courseRepository.delete(existing);
        return existing;
    }

    public List<Course> getCoursesByInstructorId(Long instructorId) {
        return courseRepository.findByInstructor_Id(instructorId);
    }
}
