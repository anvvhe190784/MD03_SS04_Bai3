package com.example.demo.service;

import com.example.demo.dto.InstructorCreateRequest;
import com.example.demo.dto.InstructorDetail;
import com.example.demo.model.Course;
import com.example.demo.model.CourseStatus;
import com.example.demo.model.Instructor;
import com.example.demo.repository.CourseRepository;
import com.example.demo.repository.StudentEnrollmentRepository;
import com.example.demo.repository.InstructorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class InstructorService {
    private final InstructorRepository instructorRepository;
    private final CourseRepository courseRepository;
    private final StudentEnrollmentRepository studentEnrollmentRepository;

    @Autowired
    public InstructorService(InstructorRepository instructorRepository,
                             CourseRepository courseRepository,
                             StudentEnrollmentRepository studentEnrollmentRepository) {
        this.instructorRepository = instructorRepository;
        this.courseRepository = courseRepository;
        this.studentEnrollmentRepository = studentEnrollmentRepository;
    }

    public List<Instructor> getAllInstructors() {
        return instructorRepository.findAll();
    }

    public Instructor getInstructorById(Long id) {
        return instructorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Instructor not found with ID: " + id));
    }

    public Instructor createInstructor(InstructorCreateRequest req) {
        Instructor instructor = new Instructor();
        instructor.setName(req.getName());
        instructor.setEmail(req.getEmail());
        return instructorRepository.save(instructor);
    }

    public Instructor updateInstructor(Long id, Instructor instructor) {
        Instructor existing = getInstructorById(id);
        existing.setName(instructor.getName());
        existing.setEmail(instructor.getEmail());
        return instructorRepository.save(existing);
    }

    public Instructor deleteInstructorById(Long id) {
        Instructor existing = getInstructorById(id);
        List<Course> courses = courseRepository.findByInstructor_Id(id);
        boolean hasActiveCourses = courses.stream()
                .anyMatch(course -> course.getStatus() == CourseStatus.ACTIVE);
        if (hasActiveCourses) {
            throw new RuntimeException("Cannot delete instructor: Instructor has active courses");
        }
        instructorRepository.delete(existing);
        return existing;
    }

    public List<InstructorDetail> getDetailedInstructors() {
        List<Instructor> instructors = instructorRepository.findAll();
        List<InstructorDetail> details = new ArrayList<>();

        for (Instructor instructor : instructors) {
            List<Course> courses = courseRepository.findByInstructor_Id(instructor.getId());
            List<Course> filteredCourses = courses.stream()
                    .filter(course -> course.getStatus() == CourseStatus.ACTIVE)
                    .filter(course -> !studentEnrollmentRepository.findByCourse_Id(course.getId()).isEmpty())
                    .toList();

            details.add(new InstructorDetail(
                    instructor.getId(),
                    instructor.getName(),
                    instructor.getEmail(),
                    filteredCourses
            ));
        }

        return details;
    }
}
