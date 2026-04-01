package com.university.student_manager.service;

import  com.university.student_manager.model.Student;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class StudentService {
    private final List<Student> students = new ArrayList<>();
    private Long nextId = 1L;

    public List<Student> getAllStudents() {
        return new ArrayList<>(students);
    }

    public Optional<Student> getStudentById(Long id){
        return students.stream()
                .filter(s -> s.getId().equals(id))
                .findFirst();
    }

    public Student createStudent(Student student){
        student.setId(nextId ++);
        students.add(student);
        return student;
    }

    public boolean deleteStudent(Long id){
        return students.removeIf(s -> s.getId().equals(id));
    }

    public Student updateStudent(Long id, Student updateStudent){
        for (Student student: students) {
            if (student.getId().equals(id))
            {
                student.setFirstName(updateStudent.getFirstName());
                student.setLastName(updateStudent.getLastName());
                student.setEmail(updateStudent.getEmail());
                student.setAge(updateStudent.getAge());

                return student;
            }
        }
        return null;
    }
}
