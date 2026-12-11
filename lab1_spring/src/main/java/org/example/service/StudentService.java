package org.example.service;

import org.example.model.Student;
import org.example.repo.InMemoryStudentRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final InMemoryStudentRepo repository;
    public StudentService(InMemoryStudentRepo repository)
    {
        this.repository = repository;
    }
    public List<Student> getAllStudents()
    {
        return repository.findAll();
    }
}
