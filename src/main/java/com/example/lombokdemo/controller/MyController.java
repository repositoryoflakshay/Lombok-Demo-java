package com.example.lombokdemo.controller;

import com.example.lombokdemo.entity.Employee;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class MyController {

    @GetMapping("/employees")
    public String getEmp(){
        Employee emp = new Employee("Lakshay", 26);
        return emp.getName()+" "+emp.getId();
    }
}
