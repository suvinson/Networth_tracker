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

    @GetMapping("/all/{username}")
    public List<BankBalance> getUserBanks(
            @PathVariable String username) {

        return repository.findByUsername(username);
    }

    @DeleteMapping("/delete/{username}")
public String deleteBanks(
        @PathVariable String username) {

    repository.deleteByUsername(username);

    return "Banks Deleted";
}
}