package com.btth1.controller;

import com.btth1.model.Employee;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class EmployeeController {

    @GetMapping("/api/v1/employees")
    public List<Employee> getAllEmployees() {
        return List.of(
            new Employee(1L, "John Doe", 5000.0),
            new Employee(2L, "Jane Smith", 6000.0),
            new Employee(3L, "JayJiff", 10000.0)
        );
    }
}
