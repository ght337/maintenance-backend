package com.example.maintenancebackend.service;

import com.example.maintenancebackend.dto.MaintenanceRequestDto;
import com.example.maintenancebackend.entity.Maintenance;
import com.example.maintenancebackend.repository.MaintenanceRepository;

import org.springframework.stereotype.Service;

@Service
public class MaintenanceService {

    private final MaintenanceRepository repository;

    public MaintenanceService(
            MaintenanceRepository repository) {

        this.repository = repository;
    }

    public Maintenance save(
            MaintenanceRequestDto dto) {

        Maintenance maintenance = new Maintenance();

        maintenance.setMessage(dto.getMessage());
        maintenance.setStartTime(dto.getStartTime());
        maintenance.setEndTime(dto.getEndTime());
        maintenance.setEnabled(dto.isEnabled());

        return repository.save(maintenance);
    }

    public Maintenance getLatest() {

        return repository.findAll()
                .stream()
                .findFirst()
                .orElse(new Maintenance());
    }
}