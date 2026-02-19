package com.shahporan.assignment.controller;

import com.shahporan.assignment.model.Student;
import com.shahporan.assignment.service.StudentService;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.ui.Model;

import static org.mockito.Mockito.*;

class StudentControllerTest {
    @Mock
    private StudentService studentService;

    @Mock
    private Model model;

    @InjectMocks
    private StudentController studentController;

    public StudentControllerTest() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testProfile() {
        Student student = new Student();
        when(studentService.getCurrentStudent()).thenReturn(student);
        studentController.profile(model);
        verify(model).addAttribute(eq("student"), eq(student));
    }
}

