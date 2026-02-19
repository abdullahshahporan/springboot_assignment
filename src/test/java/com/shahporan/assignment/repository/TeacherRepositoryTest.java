package com.shahporan.assignment.repository;

import com.shahporan.assignment.model.Teacher;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class TeacherRepositoryTest {
    @Autowired
    private TeacherRepository teacherRepository;

    @Test
    void testSaveAndFindById() {
        Teacher teacher = new Teacher();
        teacher.setName("Test Teacher");
        teacher = teacherRepository.save(teacher);
        Optional<Teacher> found = teacherRepository.findById(teacher.getId());
        assertTrue(found.isPresent());
        assertEquals("Test Teacher", found.get().getName());
    }
}

