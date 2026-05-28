package com.danielr.desafio.vehicle.infrastructure.controller;

import com.danielr.desafio.vehicle.application.dto.request.CreateVehicleRequest;
import com.danielr.desafio.vehicle.application.dto.response.VehicleResponse;
import com.danielr.desafio.vehicle.application.service.VehicleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/api/v1/vehicles")
@RequiredArgsConstructor
@RestController
public class VehicleController {

    private final VehicleService vehicleService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public VehicleResponse save(
            @RequestBody
            @Valid
            CreateVehicleRequest request
    ) {

        return vehicleService.save(request);

    }

}