package org.example.repo;

import org.example.model.Student;
import org.springframework.stereotype.Repository;

import java.util.List;


public interface StudnetRepo {
    List<Student> findAll();

}
