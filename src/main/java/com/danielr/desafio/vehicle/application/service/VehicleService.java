package com.danielr.desafio.vehicle.application.service;

import com.danielr.desafio.shared.exception.BusinessException;
import com.danielr.desafio.vehicle.application.dto.request.CreateVehicleRequest;
import com.danielr.desafio.vehicle.application.dto.response.VehicleResponse;
import com.danielr.desafio.vehicle.domain.model.Vehicle;
import com.danielr.desafio.vehicle.infrastructure.mapper.VehicleMapper;
import com.danielr.desafio.vehicle.infrastructure.persistence.VehicleJpaRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
@Slf4j
public class VehicleService {

    private final VehicleJpaRepository vehicleJpaRepository;

    private final VehicleMapper vehicleMapper;

    public VehicleResponse save(
            CreateVehicleRequest request
    ) {

        log.info(
                "Saving vehicle with license plate {}",
                request.licensePlate()
        );

        boolean existsLicensePlate =
                vehicleJpaRepository.existsByLicensePlate(
                        request.licensePlate()
                );

        if (existsLicensePlate) {

            throw new BusinessException(
                    "License plate already exists"
            );

        }

        Vehicle vehicle =
                vehicleMapper.toEntity(request);

        Vehicle savedVehicle =
                vehicleJpaRepository.save(vehicle);

        return vehicleMapper.toResponse(savedVehicle);

    }

}