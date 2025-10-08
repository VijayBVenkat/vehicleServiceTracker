package com.example.vehicleservice.controller;

import com.example.vehicleservice.entity.User;
import com.example.vehicleservice.repository.UserRepository;
import com.example.vehicleservice.dto.LoginRequest;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserRepository userRepo;

    public UserController(UserRepository userRepo) {
        this.userRepo = userRepo;
    }

    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return userRepo.save(user);
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {
        return userRepo.findByEmail(request.getEmail())
                .filter(u -> u.getPassword().equals(request.getPassword()))
                .map(u -> "Login successful for " + u.getName())
                .orElse("Invalid credentials");
    }

    @GetMapping
    public List<User> allUsers() {
        return userRepo.findAll();
    }
}
