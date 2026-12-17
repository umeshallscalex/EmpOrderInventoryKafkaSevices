package com.example.demo;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeMongoController {

    private final EmployeeMongoRepository employeeMongoRepository;

    public EmployeeMongoController(EmployeeMongoRepository employeeMongoRepository) {
        this.employeeMongoRepository = employeeMongoRepository;
    }

    @GetMapping
    public List<EmployeeDocument> getAllEmployees() {
        return employeeMongoRepository.findAll();
    }

    @PostMapping("/add")
    public List<EmployeeDocument> addEmployee(@RequestBody EmployeeDocument employeeDocument) {
        employeeMongoRepository.save(employeeDocument);
        return employeeMongoRepository.findAll();
    }
}