package com.networth.tracker.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.networth.tracker.entity.Salary;
import com.networth.tracker.repository.SalaryRepository;

@RestController
@RequestMapping("/salary")
@CrossOrigin("*")
public class SalaryController {

    @Autowired
    private SalaryRepository repository;

    @PostMapping("/save")
    public Salary saveSalary(
            @RequestBody Salary salary){

        return repository.save(salary);
    }

    @GetMapping("/all/{username}")
    public List<Salary> getUserSalary(
            @PathVariable String username){

        return repository.findByUsername(username);
    }

    @DeleteMapping("/delete/{username}")
    public String deleteSalary(
            @PathVariable String username){

        repository.deleteByUsername(username);

        return "Deleted";
    }
}