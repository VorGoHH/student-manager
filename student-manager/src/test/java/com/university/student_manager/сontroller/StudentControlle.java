package com.university.student_manager.сontroller;

import com.university.student_manager.model.Student;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.*;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class StudentControllerIntegrationTest {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    private String url() {
        return "http://localhost:" + port + "/university/students";
    }

    @Test
    void createStudent_ShouldReturn200AndStudent() {
        Student student = new Student(null, "Ivan", "Petrov", "ivan@gmail.com", 20);

        ResponseEntity<Student> response = restTemplate.postForEntity(url(), student, Student.class);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody().getId());
        assertEquals("Ivan", response.getBody().getFirstName());
    }

    @Test
    void getAllStudents_ShouldReturn200() {
        ResponseEntity<Student[]> response = restTemplate.getForEntity(url(), Student[].class);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
    }

    @Test
    void getStudentById_ShouldReturnStudent() {
        // Спочатку створюємо студента
        Student student = new Student(null, "Ivan", "Petrov", "ivan@gmail.com", 20);
        Student created = restTemplate.postForEntity(url(), student, Student.class).getBody();

        // Потім отримуємо за id
        ResponseEntity<Student> response = restTemplate.getForEntity(url() + "/" + created.getId(), Student.class);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("Ivan", response.getBody().getFirstName());
    }

    @Test
    void getStudentById_ShouldReturn404_WhenNotExists() {
        ResponseEntity<String> response = restTemplate.getForEntity(url() + "/999", String.class);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    @Test
    void updateStudent_ShouldReturnUpdatedStudent() {
        // Створюємо студента
        Student student = new Student(null, "Ivan", "Petrov", "ivan@gmail.com", 20);
        Student created = restTemplate.postForEntity(url(), student, Student.class).getBody();

        // Оновлюємо його
        Student updated = new Student(null, "Oleh", "Koval", "oleh@gmail.com", 25);
        restTemplate.put(url() + "/" + created.getId(), updated);

        // Перевіряємо що дані змінились
        Student found = restTemplate.getForEntity(url() + "/" + created.getId(), Student.class).getBody();
        assertEquals("Oleh", found.getFirstName());
        assertEquals(25, found.getAge());
    }

    @Test
    void deleteStudent_ShouldRemoveStudent() {
        // Створюємо студента
        Student student = new Student(null, "Ivan", "Petrov", "ivan@gmail.com", 20);
        Student created = restTemplate.postForEntity(url(), student, Student.class).getBody();

        // Видаляємо його
        restTemplate.delete(url() + "/" + created.getId());

        // Перевіряємо що студента більше немає
        ResponseEntity<String> response = restTemplate.getForEntity(url() + "/" + created.getId(), String.class);
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }
}