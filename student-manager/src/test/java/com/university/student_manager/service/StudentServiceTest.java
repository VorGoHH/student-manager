package com.university.student_manager.service;

import com.university.student_manager.model.Student;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class StudentServiceTest {

    private StudentService studentService;

    @BeforeEach
    void setUp() {
        studentService = new StudentService();
    }

    @Test
    void createStudent_ShouldAddStudentAndAssignId() {
        Student student = new Student(null, "Ivan", "Petrov", "ivan@gmail.com", 20);

        Student created = studentService.createStudent(student);

        assertNotNull(created.getId());
        assertEquals("Ivan", created.getFirstName());
        assertEquals("Petrov", created.getLastName());
    }

    @Test
    void getAllStudents_ShouldReturnAllStudents() {
        studentService.createStudent(new Student(null, "Ivan", "Petrov", "ivan@gmail.com", 20));
        studentService.createStudent(new Student(null, "Oleh", "Koval", "oleh@gmail.com", 22));

        List<Student> students = studentService.getAllStudents();

        assertEquals(2, students.size());
    }

    @Test
    void getStudentById_ShouldReturnStudent_WhenExists() {
        studentService.createStudent(new Student(null, "Ivan", "Petrov", "ivan@gmail.com", 20));

        Optional<Student> found = studentService.getStudentById(1L);

        assertTrue(found.isPresent());
        assertEquals("Ivan", found.get().getFirstName());
    }

    @Test
    void getStudentById_ShouldReturnEmpty_WhenNotExists() {
        Optional<Student> found = studentService.getStudentById(999L);

        assertFalse(found.isPresent());
    }

    @Test
    void updateStudent_ShouldUpdateFields() {
        studentService.createStudent(new Student(null, "Ivan", "Petrov", "ivan@gmail.com", 20));
        Student updated = new Student(null, "Oleh", "Koval", "oleh@gmail.com", 25);

        Student result = studentService.updateStudent(1L, updated);

        assertEquals("Oleh", result.getFirstName());
        assertEquals("Koval", result.getLastName());
        assertEquals(25, result.getAge());
    }

    @Test
    void updateStudent_ShouldReturnNull_WhenNotExists() {
        Student updated = new Student(null, "Oleh", "Koval", "oleh@gmail.com", 25);

        Student result = studentService.updateStudent(999L, updated);

        assertNull(result);
    }

    @Test
    void deleteStudent_ShouldRemoveStudent() {
        studentService.createStudent(new Student(null, "Ivan", "Petrov", "ivan@gmail.com", 20));

        boolean deleted = studentService.deleteStudent(1L);

        assertTrue(deleted);
        assertEquals(0, studentService.getAllStudents().size());
    }

    @Test
    void deleteStudent_ShouldReturnFalse_WhenNotExists() {
        boolean deleted = studentService.deleteStudent(999L);

        assertFalse(deleted);
    }
}
