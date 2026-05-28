package com.danielr.desafio.gps.infrastructure.mapper;

import com.danielr.desafio.gps.application.dto.request.CreateGpsEventsRequest;
import com.danielr.desafio.gps.application.dto.response.GpsEventResponse;
import com.danielr.desafio.gps.domain.model.GpsEvent;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class GpsEventMapper {

    public GpsEvent toEntity(
            CreateGpsEventsRequest request
    ) {

        return GpsEvent.builder()
                .batteryLevel(request.batteryLevel())
                .engineStatus(request.engineStatus())
                .eventTimestamp(request.eventTimestamp())
                .eventType(request.eventType())
                .latitude(request.latitude())
                .longitude(request.longitude())
                .vehicleSpeed(request.speed())
                .vehicleId(UUID.fromString(request.vehicleId()))
                .build();

    }

    public GpsEventResponse toResponse(
            GpsEvent gpsEvent
    ) {

        return GpsEventResponse.builder()
                .batteryLevel(gpsEvent.getBatteryLevel())
                .createdAt(gpsEvent.getCreatedAt())
                .engineStatus(gpsEvent.getEngineStatus())
                .eventTimestamp(gpsEvent.getEventTimestamp())
                .eventType(gpsEvent.getEventType())
                .latitude(gpsEvent.getLatitude())
                .longitude(gpsEvent.getLongitude())
                .vehicleId(gpsEvent.getVehicleId())
                .vehicleSpeed(gpsEvent.getVehicleSpeed())
                .build();

    }

}