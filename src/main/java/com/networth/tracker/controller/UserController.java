package com.networth.tracker.controller;

import com.networth.tracker.entity.User;
import com.networth.tracker.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
@CrossOrigin("*")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/register")
    public User registerUser(@RequestBody User user) {

        return userRepository.save(user);
    }

    @PostMapping("/login")
    public String loginUser(@RequestBody User user) {

        User existingUser =
                userRepository.findByEmail(user.getEmail());

        if(existingUser == null) {
            return "User not found";
        }

        if(existingUser.getPassword().equals(user.getPassword())) 
        {
            return "Login Success";
        }
        return "Invalid Password";
    }
}