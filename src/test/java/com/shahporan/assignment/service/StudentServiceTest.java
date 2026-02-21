package com.shahporan.assignment.service;

import com.shahporan.assignment.model.Student;
import com.shahporan.assignment.repository.StudentRepository;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

// Unit Test: Tests StudentService logic with mocked repository
class StudentServiceTest {
    @Mock
    private StudentRepository studentRepository;

    @InjectMocks
    private StudentService studentService;

    public StudentServiceTest() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetStudentById_Found() {
        Student student = new Student();
        student.setId(1L);
        when(studentRepository.findById(1L)).thenReturn(Optional.of(student));

        Student found = studentService.getStudentById(1L);

        assertNotNull(found);
        assertEquals(1L, found.getId());
        verify(studentRepository).findById(1L);
    }

    @Test
    void testGetStudentById_NotFound() {
        when(studentRepository.findById(99L)).thenReturn(Optional.empty());

        Student found = studentService.getStudentById(99L);

        assertNull(found);
    }

    @Test
    void testGetStudentByUsername() {
        Student student = new Student();
        student.setUsername("john");
        when(studentRepository.findByUsername("john")).thenReturn(Optional.of(student));

        Student found = studentService.getStudentByUsername("john");

        assertNotNull(found);
        assertEquals("john", found.getUsername());
    }
}

