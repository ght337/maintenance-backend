package com.example.maintenancebackend.repository;


import com.example.maintenancebackend.entity.Maintenance;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MaintenanceRepository
        extends JpaRepository<Maintenance, Long> {
}
