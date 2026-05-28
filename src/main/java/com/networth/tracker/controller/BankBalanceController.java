package com.networth.tracker.controller;

import com.networth.tracker.entity.BankBalance;
import com.networth.tracker.repository.BankBalanceRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bank")
@CrossOrigin("*")
public class BankBalanceController {

    @Autowired
    private BankBalanceRepository repository;

    @PostMapping("/save")
    public BankBalance saveBalance(@RequestBody BankBalance bankBalance) {
        return repository.save(bankBalance);
    }

    @GetMapping("/all")
    public List<BankBalance> getAllBalances() {
        return repository.findAll();
    }
    @DeleteMapping("/deleteAll")
    public String deleteAllBanks()
    {
        repository.deleteAll();
        return "All Banks Deleted";
    }
}