package com.example.vehicleservice.controller;

import com.example.vehicleservice.entity.*;
import com.example.vehicleservice.repository.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/vehicles")
public class VehicleController {
    private final VehicleRepository vehicleRepo;
    private final UserRepository userRepo;

    public VehicleController(VehicleRepository vehicleRepo, UserRepository userRepo) {
        this.vehicleRepo = vehicleRepo;
        this.userRepo = userRepo;
    }

    @PostMapping
    public Vehicle addVehicle(@RequestParam Long userId, @RequestBody Vehicle vehicle) {
        User user = userRepo.findById(userId).orElseThrow();
        vehicle.setUser(user);
        return vehicleRepo.save(vehicle);
    }

    @GetMapping
    public List<Vehicle> getVehicles(@RequestParam Long userId) {
        return vehicleRepo.findByUserId(userId);
    }
}
