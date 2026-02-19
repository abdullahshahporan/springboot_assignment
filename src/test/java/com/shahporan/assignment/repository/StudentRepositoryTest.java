package com.shahporan.assignment.repository;

import com.shahporan.assignment.model.Student;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class StudentRepositoryTest {
    @Autowired
    private StudentRepository studentRepository;

    @Test
    void testSaveAndFindById() {
        Student student = new Student();
        student.setName("Test Student");
        student = studentRepository.save(student);
        Optional<Student> found = studentRepository.findById(student.getId());
        assertTrue(found.isPresent());
        assertEquals("Test Student", found.get().getName());
    }
}

