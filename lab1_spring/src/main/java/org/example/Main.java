package org.example;

import org.example.config.ScanConfig;
import org.example.controller.StudentController;
import org.example.repo.InMemoryStudentRepo;
import org.example.service.StudentService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
       // plain injection
        // InMemoryStudentRepo repo = new InMemoryStudentRepo();
//        StudentService service = new StudentService(repo);
//        StudentController controller = new StudentController(service);
//        controller.printStudents();


        // using xml
//        try (var ctx = new ClassPathXmlApplicationContext("beans.xml")) {
//            ctx.getBean(StudentController.class).printStudents();
//        }

        try (var ctx = new AnnotationConfigApplicationContext(ScanConfig.class)) {
            ctx.getBean(StudentController.class).printStudents();
        }

    }
}