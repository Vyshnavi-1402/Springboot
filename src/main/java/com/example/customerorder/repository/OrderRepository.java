package com.example.customerorder.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.customerorder.entity.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
