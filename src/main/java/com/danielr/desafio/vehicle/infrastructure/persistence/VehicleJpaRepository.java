package com.danielr.desafio.vehicle.infrastructure.persistence;

import com.danielr.desafio.vehicle.domain.model.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface VehicleJpaRepository extends JpaRepository<Vehicle, UUID> {

    boolean existsByLicensePlate(
            String licensePlate
    );

}