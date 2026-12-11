package org.example.config;

import org.example.controller.StudentController;
import org.example.repo.InMemoryStudentRepo;
import org.example.repo.StudnetRepo;
import org.example.service.StudentService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
public class BeanConfig {

    @Bean
    public StudnetRepo studentRepository() {
        return new InMemoryStudentRepo();
    }

    @Bean
    public StudentService studentService(InMemoryStudentRepo repository) {
        return new StudentService(repository);
    }

    @Bean
    public StudentController studentController(StudentService service) {
        return new StudentController(service);
    }
}