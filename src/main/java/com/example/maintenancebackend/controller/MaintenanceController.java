package com.example.maintenancebackend.controller;

import com.example.maintenancebackend.dto.MaintenanceRequestDto;
import com.example.maintenancebackend.entity.Maintenance;
import com.example.maintenancebackend.service.MaintenanceService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/maintenance")
@CrossOrigin(origins = "http://localhost:4300")
public class MaintenanceController {

    private final MaintenanceService service;

    public MaintenanceController(MaintenanceService service) {
        this.service = service;
    }

    @PostMapping
    public Maintenance save(
            @RequestBody MaintenanceRequestDto dto) {

        return service.save(dto);
    }

    @GetMapping
    public Maintenance getMaintenance() {
        return service.getLatest();
    }
}