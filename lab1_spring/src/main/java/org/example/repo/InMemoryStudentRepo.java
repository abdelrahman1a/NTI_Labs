package org.example.repo;

import org.example.model.Student;
import org.springframework.stereotype.Repository;

import java.util.List;

public class InMemoryStudentRepo implements StudnetRepo{
    @Override
    public List<Student> findAll() {
        return List.of(new Student(1, "Ahmed"), new Student(2, "Sara"));    }
}
