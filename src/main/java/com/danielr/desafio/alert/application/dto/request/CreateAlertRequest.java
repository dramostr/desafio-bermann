package com.danielr.desafio.alert.application.dto.request;

import com.danielr.desafio.alert.domain.enums.AlertType;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record CreateAlertRequest (
        @NotNull
        AlertType alertType,

        @NotNull
        UUID gpsEventId,

        String message
){
}
