package com.networth.tracker.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.networth.tracker.entity.Liability;
import com.networth.tracker.repository.LiabilityRepository;

@RestController
@RequestMapping("/liability")
@CrossOrigin("*")

public class LiabilityController {

    @Autowired
    private LiabilityRepository repository;

    @PostMapping("/save")
    public Liability saveLiability(
            @RequestBody Liability liability){

        return repository.save(liability);
    }

    @GetMapping("/all")
    public List<Liability> getAllLiabilities(){

        return repository.findAll();
    }

    @DeleteMapping("/deleteAll")
    public String deleteAllLiabilities(){

        repository.deleteAll();

        return "All Liabilities Deleted";
    }
}