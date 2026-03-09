package com.example.skill5;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.example.skill5.model.Student;

@SpringBootApplication
public class Skill5Application implements CommandLineRunner {

    private final ApplicationContext context;

    public Skill5Application(ApplicationContext context) {
        this.context = context;
    }

    public static void main(String[] args) {
        SpringApplication.run(Skill5Application.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        Student student = context.getBean(Student.class);
        System.out.println(student);
    }
}
