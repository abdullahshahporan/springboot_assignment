package com.shahporan.assignment.service;

import com.shahporan.assignment.model.Course;
import com.shahporan.assignment.model.Student;
import com.shahporan.assignment.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;

@Service
@Transactional
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student getStudentById(Long id) {
        return studentRepository.findById(id).orElse(null);
    }

    public Student getStudentByUsername(String username) {
        return studentRepository.findByUsername(username).orElse(null);
    }

    public Set<Course> getEnrolledCourses(Long studentId) {
        Student student = studentRepository.findById(studentId).orElse(null);
        return student != null ? student.getEnrolledCourses() : Set.of();
    }
}
