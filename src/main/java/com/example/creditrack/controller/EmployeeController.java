package com.example.creditrack.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.creditrack.model.Employee;
import com.example.creditrack.service.EmployeeService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("api/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @PostMapping("/add")
    public Employee postMethodName(@RequestBody Employee employee) {
        //TODO: process POST request
        return employeeService.addEmployee(employee);
    }
    

}
