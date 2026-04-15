package com.example.demo123.controller;

import com.example.demo123.DTO.Employee;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
public class EmployeeController {

    private final ResponseEntityExceptionHandler responseEntityExceptionHandler;

    public EmployeeController(ResponseEntityExceptionHandler responseEntityExceptionHandler) {
        this.responseEntityExceptionHandler = responseEntityExceptionHandler;
    }

    @GetMapping("/employee")
    public List<String> getEmployee() {
        List<String> employees = new ArrayList<>();
        employees.add("emp1");
        return employees;
    }

    @PostMapping("/employee")
    public ResponseEntity<List<Employee>> addEmployee(@Valid @RequestBody Employee emp){
        List<Employee> employee = new ArrayList<>();
        employee.add(emp);
        return ResponseEntity.ok(employee);

    }
}
