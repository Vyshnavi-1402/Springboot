package com.example.studentcourse;

import java.util.Set;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.example.studentcourse.entity.Course;
import com.example.studentcourse.entity.Student;
import com.example.studentcourse.repository.CourseRepository;
import com.example.studentcourse.repository.StudentRepository;

@SpringBootApplication
public class StudentcourseApplication {

    public static void main(String[] args) {
        SpringApplication.run(StudentcourseApplication.class, args);
    }

    @Bean
    CommandLineRunner run(StudentRepository studentRepo,
                          CourseRepository courseRepo) {

        return args -> {

            Course c1 = new Course();
            c1.setCourseName("Java");

            Course c2 = new Course();
            c2.setCourseName("Spring");

            courseRepo.save(c1);
            courseRepo.save(c2);

            Student s1 = new Student();
            s1.setName("Alice");
            s1.setCourses(Set.of(c1, c2));

            Student s2 = new Student();
            s2.setName("Bob");
            s2.setCourses(Set.of(c1));

            studentRepo.save(s1);
            studentRepo.save(s2);
        };
    }
}
