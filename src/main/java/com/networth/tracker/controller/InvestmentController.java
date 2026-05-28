package com.networth.tracker.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.networth.tracker.entity.Investment;
import com.networth.tracker.repository.InvestmentRepository;

@RestController
@RequestMapping("/investment")
@CrossOrigin("*")

public class InvestmentController {

    @Autowired
    private InvestmentRepository repository;

    @PostMapping("/save")
    public Investment saveInvestment(
            @RequestBody Investment investment) {

        return repository.save(investment);
    }

    @GetMapping("/all")
    public List<Investment> getAllInvestments() {

        return repository.findAll();
    }

    @DeleteMapping("/deleteAll")
    public String deleteAllInvestments() {

        repository.deleteAll();

        return "All Investments Deleted";
    }
}