package com.shahporan.assignment.repository;

import com.shahporan.assignment.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    Optional<Student> findByUsername(String username);

    @Query("SELECT s FROM Student s LEFT JOIN FETCH s.enrolledCourses WHERE s.id = :id")
    Optional<Student> findByIdWithCourses(@Param("id") Long id);
}
