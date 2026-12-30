package com.example.demo.Student;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.time.Month;
import java.util.List;

@Configuration
public class StudentConfig {
    @Bean
    CommandLineRunner commandLineRunner(StudentRepository repo){
        return args -> {

            Student s1 = new Student(
                    "pooarasu",
                    "pooarasu@gmail.com",
                    LocalDate.of(2002, Month.MARCH,29)
            );
            Student s2 = new Student(
                    "dummy",
                    "dummy@gmail.com",
                    LocalDate.of(2002, Month.MARCH,29)
            );
            repo.saveAll(List.of(s1,s2));
        };
    }
}
