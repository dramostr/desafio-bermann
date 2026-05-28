package com.danielr.desafio.gps.application.dto.response;

import com.danielr.desafio.gps.domain.enums.EventType;
import lombok.Builder;

import java.time.Instant;
import java.util.UUID;

@Builder
public record GpsEventResponse(

        Integer batteryLevel,
        Instant createdAt,
        Boolean engineStatus,
        Instant eventTimestamp,
        EventType eventType,
        UUID id,
        Double latitude,
        Double longitude,
        UUID vehicleId,
        Integer vehicleSpeed
) {
}
