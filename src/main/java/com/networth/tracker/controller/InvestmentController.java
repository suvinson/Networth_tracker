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

   @GetMapping("/all/{username}")
public List<Investment> getAllInvestments(
        @PathVariable String username) {

    return repository.findByUsername(username);
}

@DeleteMapping("/delete/{username}")
public String deleteInvestments(
        @PathVariable String username) {

    System.out.println("Deleting user: " + username);

    repository.deleteByUsername(username);

    System.out.println("Deleted successfully");

    return "Deleted";
}
}