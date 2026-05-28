package com.danielr.desafio.vehicle.application.dto.response;

import lombok.Builder;

import java.time.Instant;
import java.util.UUID;

@Builder
public record VehicleResponse(

        String brand,
        Instant createdAt,
        UUID id,
        String licensePlate,
        Double odometer,
        Integer year

) {
}