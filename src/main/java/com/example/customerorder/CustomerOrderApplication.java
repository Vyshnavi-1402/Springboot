package com.example.customerorder;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.example.customerorder.entity.Customer;
import com.example.customerorder.entity.Order;
import com.example.customerorder.repository.CustomerRepository;

import java.util.Arrays;

@SpringBootApplication
public class CustomerOrderApplication {

    public static void main(String[] args) {
        SpringApplication.run(CustomerOrderApplication.class, args);
    }

    @Bean
    CommandLineRunner run(CustomerRepository customerRepository) {
        return args -> {

            Customer customer = new Customer();
            customer.setName("Vyshnavi");

            Order o1 = new Order();
            o1.setProductName("Laptop");
            o1.setCustomer(customer);

            Order o2 = new Order();
            o2.setProductName("Mobile");
            o2.setCustomer(customer);

            customer.setOrders(Arrays.asList(o1, o2));

            customerRepository.save(customer); // saves customer + orders
        };
    }
}
