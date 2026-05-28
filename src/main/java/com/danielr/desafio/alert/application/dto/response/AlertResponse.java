package com.danielr.desafio.alert.application.dto.response;

import com.danielr.desafio.alert.domain.enums.AlertType;
import lombok.Builder;

import java.time.Instant;
import java.util.UUID;

@Builder
public record AlertResponse(

        Instant createdAt,
        UUID id,
        AlertType alertType,
        UUID gpsEventId,
        String message

) {
}
