package com.shahporan.assignment.config;

import com.shahporan.assignment.model.Role;
import com.shahporan.assignment.model.Student;
import com.shahporan.assignment.model.Teacher;
import com.shahporan.assignment.repository.StudentRepository;
import com.shahporan.assignment.repository.TeacherRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initData(TeacherRepository teacherRepository,
                                      StudentRepository studentRepository,
                                      PasswordEncoder passwordEncoder) {
        return args -> {
            // Create default teacher if not exists
            if (teacherRepository.findByUsername("teacher").isEmpty()) {
                Teacher teacher = new Teacher();
                teacher.setUsername("teacher");
                teacher.setPassword(passwordEncoder.encode("password"));
                teacher.setRole(Role.TEACHER);
                teacher.setFirstName("John");
                teacher.setLastName("Doe");
                teacher.setDesignation("Professor");
                teacher.setEmail("teacher@example.com");
                teacher.setPhoneNumber("123-456-7890");
                teacherRepository.save(teacher);
                System.out.println("✅ Default teacher created - username: teacher, password: password");
            }

            // Create default student if not exists
            if (studentRepository.findByUsername("student").isEmpty()) {
                Student student = new Student();
                student.setUsername("student");
                student.setPassword(passwordEncoder.encode("test"));
                student.setRole(Role.STUDENT);
                student.setFirstName("Jane");
                student.setLastName("Smith");
                student.setStudentId("S001");
                student.setEmail("student@example.com");
                student.setPhoneNumber("098-765-4321");
                studentRepository.save(student);
                System.out.println("✅ Default student created - username: student, password: test");
            }
        };
    }
}
