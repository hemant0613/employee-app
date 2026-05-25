package com.devops.employeeapp.controller;

import com.devops.employeeapp.model.Employee;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class EmployeeController {

    @GetMapping("/")
    public String home() {
        return "Employee App Running Successfully";
    }

    @GetMapping("/health")
    public String health() {
        return "Application Healthy";
    }

    @GetMapping("/employee")
    public Employee employee() {
        return new Employee(
                101,
                "Hemant",
                "Monitoring",
                50000
        );
    }

    @GetMapping("/employees")
    public List<Employee> employees() {

        return List.of(

                new Employee(
                        101,
                        "Hemant",
                        "Monitoring",
                        50000
                ),

                new Employee(
                        102,
                        "Rahul",
                        "DevOps",
                        60000
                ),

                new Employee(
                        103,
                        "Amit",
                        "Cloud",
                        70000
                )
        );
    }
}