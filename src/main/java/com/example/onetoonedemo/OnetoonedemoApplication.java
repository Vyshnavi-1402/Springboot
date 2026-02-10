package com.example.onetoonedemo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.example.onetoonedemo.entity.Passport;
import com.example.onetoonedemo.entity.Person;
import com.example.onetoonedemo.repository.PersonRepository;

@SpringBootApplication
public class OnetoonedemoApplication implements CommandLineRunner {

    @Autowired
    private PersonRepository personRepository; // must be @Autowired

    public static void main(String[] args) {
        SpringApplication.run(OnetoonedemoApplication.class, args);
    }

    @Override
    public void run(String... args) {

        Passport passport = new Passport();
        passport.setPassportNumber("IND123456");

        Person person = new Person();
        person.setName("Vyshnavi");
        person.setPassport(passport);

        personRepository.save(person); // This will work if above points are correct

        System.out.println("Person and Passport saved successfully");
    }
}

