package com.example.maintenancebackend.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class MaintenanceRequestDto {

    private String message;

    private LocalDateTime startTime;

    private LocalDateTime endTime;

    private boolean enabled;
}