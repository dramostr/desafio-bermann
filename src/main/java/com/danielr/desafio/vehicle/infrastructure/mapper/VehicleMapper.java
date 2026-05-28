package com.danielr.desafio.vehicle.infrastructure.mapper;

import com.danielr.desafio.vehicle.application.dto.request.CreateVehicleRequest;
import com.danielr.desafio.vehicle.application.dto.response.VehicleResponse;
import com.danielr.desafio.vehicle.domain.model.Vehicle;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class VehicleMapper {

    public Vehicle toEntity(
            CreateVehicleRequest request
    ) {

        return Vehicle.builder()
                .brand(request.brand())
                .licensePlate(request.licensePlate())
                .odometer(request.odometer())
                .year(request.year())
                .build();

    }

    public VehicleResponse toResponse(
            Vehicle vehicle
    ) {

        return VehicleResponse.builder()
                .brand(vehicle.getBrand())
                .createdAt(vehicle.getCreatedAt())
                .licensePlate(vehicle.getLicensePlate())
                .odometer(vehicle.getOdometer())
                .year(vehicle.getYear())
                .build();

    }

}