package com.example.onetoonedemo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.onetoonedemo.entity.Person;

@Repository
public interface PersonRepository extends JpaRepository<Person, Long> {
    
    // No code needed here
    // JpaRepository already provides:
    // save(), findAll(), findById(), deleteById(), etc.
}
