package com.danielr.desafio.vehicle.application.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateVehicleRequest(

        @NotBlank
        String brand,

        @NotBlank
        String licensePlate,

        @NotNull
        @Min(0)
        Double odometer,

        @NotNull
        Integer year

) {
}