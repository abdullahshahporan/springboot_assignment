package com.shahporan.assignment.controller;

import com.shahporan.assignment.model.Student;
import com.shahporan.assignment.service.StudentService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/student")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("/profile")
    public String viewProfile(@AuthenticationPrincipal UserDetails userDetails, Model model) {
        Student student = studentService.getStudentByUsername(userDetails.getUsername());
        model.addAttribute("student", student);
        return "student/profile";
    }
    
    @GetMapping("/courses")
    public String viewCourses(@AuthenticationPrincipal UserDetails userDetails, Model model) {
        Student student = studentService.getStudentByUsername(userDetails.getUsername());
        if (student != null) {
            model.addAttribute("courses", student.getEnrolledCourses());
        }
        return "student/courses";
    }
}
