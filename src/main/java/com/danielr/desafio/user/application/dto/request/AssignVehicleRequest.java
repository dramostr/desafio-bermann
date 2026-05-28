package com.danielr.desafio.user.application.dto.request;

import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record AssignVehicleRequest(

        @NotNull
        UUID userId,

        @NotNull
        UUID vehicleId

) {
}