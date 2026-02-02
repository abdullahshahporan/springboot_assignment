package com.shahporan.assignment.service;

import com.shahporan.assignment.model.Course;
import com.shahporan.assignment.model.Department;
import com.shahporan.assignment.model.Student;
import com.shahporan.assignment.model.Teacher;
import com.shahporan.assignment.repository.CourseRepository;
import com.shahporan.assignment.repository.DepartmentRepository;
import com.shahporan.assignment.repository.StudentRepository;
import com.shahporan.assignment.repository.TeacherRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class TeacherService {

    private final StudentRepository studentRepository;
    private final TeacherRepository teacherRepository;
    private final DepartmentRepository departmentRepository;
    private final CourseRepository courseRepository;
    private final PasswordEncoder passwordEncoder;

    public TeacherService(StudentRepository studentRepository, TeacherRepository teacherRepository,
                          DepartmentRepository departmentRepository, CourseRepository courseRepository,
                          PasswordEncoder passwordEncoder) {
        this.studentRepository = studentRepository;
        this.teacherRepository = teacherRepository;
        this.departmentRepository = departmentRepository;
        this.courseRepository = courseRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // Student CRUD
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Student getStudentById(Long id) {
        return studentRepository.findById(id).orElse(null);
    }

    public Student getStudentByIdWithCourses(Long id) {
        return studentRepository.findByIdWithCourses(id).orElse(null);
    }

    public Student saveStudent(Student student) {
        if (student.getId() == null) {
            student.setPassword(passwordEncoder.encode(student.getPassword()));
        } else {
            Student existing = studentRepository.findById(student.getId()).orElse(null);
            if (existing != null && (student.getPassword() == null || student.getPassword().isEmpty())) {
                student.setPassword(existing.getPassword());
            } else if (student.getPassword() != null && !student.getPassword().isEmpty()) {
                student.setPassword(passwordEncoder.encode(student.getPassword()));
            }
        }
        return studentRepository.save(student);
    }

    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }

    // Teacher CRUD (Profile Management)
    public Teacher getTeacherById(Long id) {
        return teacherRepository.findById(id).orElse(null);
    }

    public Teacher getTeacherByUsername(String username) {
        return teacherRepository.findByUsername(username).orElse(null);
    }

    public List<Teacher> getAllTeachers() {
        return teacherRepository.findAll();
    }

    public Teacher updateTeacher(Teacher teacher) {
        Teacher existing = teacherRepository.findById(teacher.getId()).orElse(null);
        if (existing != null) {
            if (teacher.getPassword() == null || teacher.getPassword().isEmpty()) {
                teacher.setPassword(existing.getPassword());
            } else {
                teacher.setPassword(passwordEncoder.encode(teacher.getPassword()));
            }
            teacher.setRole(existing.getRole());
        }
        return teacherRepository.save(teacher);
    }

    // Department CRUD
    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }

    public Department getDepartmentById(Long id) {
        return departmentRepository.findById(id).orElse(null);
    }

    public Department saveDepartment(Department department) {
        return departmentRepository.save(department);
    }

    public void deleteDepartment(Long id) {
        departmentRepository.deleteById(id);
    }

    // Course CRUD
    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    public Course getCourseById(Long id) {
        return courseRepository.findById(id).orElse(null);
    }

    public Course saveCourse(Course course) {
        return courseRepository.save(course);
    }

    public void deleteCourse(Long id) {
        courseRepository.deleteById(id);
    }

    // Course Enrollment Management
    public void enrollStudentInCourse(Long studentId, Long courseId) {
        Student student = studentRepository.findById(studentId).orElse(null);
        Course course = courseRepository.findById(courseId).orElse(null);
        if (student != null && course != null) {
            student.getEnrolledCourses().add(course);
            studentRepository.save(student);
        }
    }

    public void unenrollStudentFromCourse(Long studentId, Long courseId) {
        Student student = studentRepository.findById(studentId).orElse(null);
        Course course = courseRepository.findById(courseId).orElse(null);
        if (student != null && course != null) {
            student.getEnrolledCourses().remove(course);
            studentRepository.save(student);
        }
    }
}
