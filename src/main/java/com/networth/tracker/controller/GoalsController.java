package com.networth.tracker.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.networth.tracker.entity.Goals;
import com.networth.tracker.repository.GoalsRepository;

@RestController
@RequestMapping("/goals")

@CrossOrigin("*")

public class GoalsController {

    @Autowired

    private GoalsRepository repository;

    @PostMapping("/save")

    public Goals saveGoal(
    @RequestBody Goals goals){

        return repository.save(goals);
    }

    @GetMapping("/all")

    public List<Goals> getAllGoals(){

        return repository.findAll();
    }

    @DeleteMapping("/deleteAll")

    public void deleteAllGoals(){

        repository.deleteAll();
    }
}