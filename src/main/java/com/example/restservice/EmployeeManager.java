package com.example.restservice;

import com.example.restservice.Employee;

import java.util.ArrayList;
import java.util.List;

public class EmployeeManager {

    private static List<Employee> employeeList = new ArrayList<>();

    static {
        employeeList.add(new Employee(
                "E001", "Aryan", "Gaikwad",
                "aryan@hpe.com", "Software Intern"
        ));
        employeeList.add(new Employee(
                "E002", "John", "Doe",
                "john@hpe.com", "Backend Engineer"
        ));
    }

    public static List<Employee> getEmployees() {
        return employeeList;
    }

    public static void addEmployee(Employee employee) {
        employeeList.add(employee);
    }
}