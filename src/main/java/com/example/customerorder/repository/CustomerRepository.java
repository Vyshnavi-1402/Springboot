package com.example.customerorder.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.customerorder.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
