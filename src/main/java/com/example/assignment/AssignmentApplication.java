package com.example.assignment;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AssignmentApplication implements CommandLineRunner {

    private final HiringService hiringService;

    public AssignmentApplication(HiringService hiringService) {
        this.hiringService = hiringService;
    }

    public static void main(String[] args) {
        SpringApplication.run(AssignmentApplication.class, args);
    }

    @Override
    public void run(String... args) {
        hiringService.startProcess();
    }
}
