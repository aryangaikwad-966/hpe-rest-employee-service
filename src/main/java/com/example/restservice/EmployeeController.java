package com.example.restservice;

import com.example.restservice.EmployeeManager;
import com.example.restservice.Employee;
import com.example.restservice.Employees;
import org.springframework.web.bind.annotation.*;

@RestController
public class EmployeeController {

    @GetMapping("/employees")
    public Employees getAllEmployees() {
        Employees employees = new Employees();
        employees.setEmployees(EmployeeManager.getEmployees());
        return employees;
    }

    @PostMapping("/employees")
    public String addEmployee(@RequestBody Employee employee) {
        EmployeeManager.addEmployee(employee);
        return "Employee added successfully";
    }
}