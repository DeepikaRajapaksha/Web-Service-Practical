package com.example.student_service;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class StudentServiceApplication implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(StudentServiceApplication.class, args);
    }

    @Override
    public void run(String... args) {
        jakarta.xml.ws.Endpoint.publish(
            "http://localhost:8081/soap/student",
            new com.example.student_service.soap.StudentSoapService()
        );
    }
}

