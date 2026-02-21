package com.shahporan.assignment.service;

import com.shahporan.assignment.model.Department;
import com.shahporan.assignment.model.Student;
import com.shahporan.assignment.model.Teacher;
import com.shahporan.assignment.repository.CourseRepository;
import com.shahporan.assignment.repository.DepartmentRepository;
import com.shahporan.assignment.repository.StudentRepository;
import com.shahporan.assignment.repository.TeacherRepository;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

// Unit Test: Tests TeacherService logic with mocked repositories
class TeacherServiceTest {
    @Mock private TeacherRepository teacherRepository;
    @Mock private StudentRepository studentRepository;
    @Mock private DepartmentRepository departmentRepository;
    @Mock private CourseRepository courseRepository;
    @Mock private PasswordEncoder passwordEncoder;

    @InjectMocks
    private TeacherService teacherService;

    public TeacherServiceTest() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetTeacherById() {
        Teacher teacher = new Teacher();
        teacher.setId(1L);
        when(teacherRepository.findById(1L)).thenReturn(Optional.of(teacher));

        Teacher found = teacherService.getTeacherById(1L);

        assertNotNull(found);
        assertEquals(1L, found.getId());
    }

    @Test
    void testGetAllStudents() {
        when(studentRepository.findAll()).thenReturn(Arrays.asList(new Student(), new Student()));

        List<Student> students = teacherService.getAllStudents();

        assertEquals(2, students.size());
    }

    @Test
    void testGetAllDepartments() {
        when(departmentRepository.findAll()).thenReturn(Arrays.asList(new Department()));

        List<Department> depts = teacherService.getAllDepartments();

        assertEquals(1, depts.size());
    }

    @Test
    void testDeleteStudent() {
        teacherService.deleteStudent(1L);
        verify(studentRepository).deleteById(1L);
    }
}

