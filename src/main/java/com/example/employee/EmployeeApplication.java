package com.example.employee;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.example.employee.entity.Department;
import com.example.employee.entity.Employee;
import com.example.employee.repository.DepartmentRepository;
import com.example.employee.repository.EmployeeRepository;

@SpringBootApplication
public class EmployeeApplication {

	public static void main(String[] args) {
		SpringApplication.run(EmployeeApplication.class, args);
	}
	@Bean
	CommandLineRunner run(EmployeeRepository employeeRepo,
	                      DepartmentRepository departmentRepo) {

	    return args -> {

	        Department dept = new Department();
	        dept.setDeptName("IT");
	        departmentRepo.save(dept);

	        Employee e1 = new Employee();
	        e1.setName("Alice");
	        e1.setDepartment(dept);

	        Employee e2 = new Employee();
	        e2.setName("Bob");
	        e2.setDepartment(dept);

	        employeeRepo.save(e1);
	        employeeRepo.save(e2);
	    };
	}

}
