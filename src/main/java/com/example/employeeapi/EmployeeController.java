package com.example.employeeapi;



import com.example.employeeapi.Employee;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
public class EmployeeController {

    @GetMapping("/employees")
    public List<Employee> getAllEmployees() {
        return Arrays.asList(
                new Employee(101, "Raji", 50000),
                new Employee(102, "Siva", 60000),
                new Employee(103, "Hari", 55000)
        );
    }
}
