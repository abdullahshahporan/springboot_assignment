package com.shahporan.assignment.repository;

import com.shahporan.assignment.model.Role;
import com.shahporan.assignment.model.Student;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

// Integration Test: Tests JPA repository with embedded H2 database
@DataJpaTest
class StudentRepositoryTest {
    @Autowired
    private StudentRepository studentRepository;

    @Test
    void testSaveAndFindById() {
        Student student = new Student();
        student.setUsername("teststudent");
        student.setPassword("password");
        student.setRole(Role.STUDENT);
        student.setFirstName("Test");
        student.setLastName("Student");

        student = studentRepository.save(student);

        Optional<Student> found = studentRepository.findById(student.getId());
        assertTrue(found.isPresent());
        assertEquals("Test", found.get().getFirstName());
    }

    @Test
    void testFindByUsername() {
        Student student = new Student();
        student.setUsername("john123");
        student.setPassword("pass");
        student.setRole(Role.STUDENT);
        student.setFirstName("John");
        studentRepository.save(student);

        Optional<Student> found = studentRepository.findByUsername("john123");
        assertTrue(found.isPresent());
        assertEquals("John", found.get().getFirstName());
    }
}

