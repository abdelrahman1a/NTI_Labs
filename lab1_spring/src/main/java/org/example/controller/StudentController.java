package org.example.controller;

import org.example.service.StudentService;
import org.springframework.stereotype.Controller;

@Controller
public class StudentController {
    private final StudentService service;
    public StudentController(StudentService service) {
        this.service = service;
    }
    public void printStudents() {
        service.getAllStudents().forEach(System.out::println);
    }
}
