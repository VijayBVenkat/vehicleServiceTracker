package com.example.vehicleservice.controller;

import com.example.vehicleservice.entity.*;
import com.example.vehicleservice.repository.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/services")
public class ServiceRecordController {
    private final ServiceRecordRepository serviceRepo;
    private final VehicleRepository vehicleRepo;

    public ServiceRecordController(ServiceRecordRepository serviceRepo, VehicleRepository vehicleRepo) {
        this.serviceRepo = serviceRepo;
        this.vehicleRepo = vehicleRepo;
    }

    @PostMapping("/{vehicleId}")
    public ServiceRecord addService(@PathVariable Long vehicleId, @RequestBody ServiceRecord record) {
        Vehicle vehicle = vehicleRepo.findById(vehicleId).orElseThrow();
        record.setVehicle(vehicle);
        return serviceRepo.save(record);
    }

    @GetMapping("/{vehicleId}")
    public List<ServiceRecord> getServices(@PathVariable Long vehicleId) {
        return serviceRepo.findByVehicleId(vehicleId);
    }
}
