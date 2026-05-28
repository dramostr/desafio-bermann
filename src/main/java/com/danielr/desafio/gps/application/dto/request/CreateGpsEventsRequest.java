package com.danielr.desafio.gps.application.dto.request;

import com.danielr.desafio.gps.domain.enums.EventType;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.Instant;
import java.util.UUID;

public record CreateGpsEventsRequest (
        Integer batteryLevel,

        Boolean engineStatus,

        @NotNull
        Instant eventTimestamp,

        @NotNull
        EventType eventType,

        @NotNull
        @Min(-90)
        @Max(90)
        Double latitude,

        @NotNull
        @Min(-180)
        @Max(180)
        Double longitude,

        @NotNull
        @Min(0)
        Integer speed,

        @NotBlank
        String vehicleId
) {
}
