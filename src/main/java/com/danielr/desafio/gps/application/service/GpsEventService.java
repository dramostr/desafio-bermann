package com.danielr.desafio.gps.application.service;

import com.danielr.desafio.gps.application.dto.request.CreateGpsEventsRequest;
import com.danielr.desafio.gps.application.dto.response.GpsEventResponse;
import com.danielr.desafio.gps.domain.model.GpsEvent;
import com.danielr.desafio.gps.infrastructure.mapper.GpsEventMapper;
import com.danielr.desafio.gps.infrastructure.persistence.GpsEventJpaRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@RequiredArgsConstructor
@Service
@Slf4j
public class GpsEventService {

    private final GpsEventJpaRepository gpsEventJpaRepository;

    private final GpsEventMapper gpsEventMapper;

    public List<GpsEventResponse> getLast50EventsByVehicleId(
            UUID vehicleId
    ) {

        log.info(
                "Getting last 50 gps events for vehicle id: {}",
                vehicleId
        );

        List<GpsEvent> gpsEvents =
                gpsEventJpaRepository
                        .findTop50ByVehicleIdOrderByEventTimestampDesc(
                                vehicleId
                        );

        return gpsEvents.stream()
                .map(gpsEventMapper::toResponse)
                .toList();

    }

    public GpsEventResponse save(
            CreateGpsEventsRequest request
    ) {

        log.info(
                "Saving gps event for vehicle id: {}",
                request.vehicleId()
        );

        if (request.eventTimestamp().isAfter(Instant.now())) {

            throw new IllegalArgumentException(
                    "Event timestamp cannot be future"
            );

        }

        GpsEvent gpsEvent =
                gpsEventMapper.toEntity(request);

        GpsEvent savedGpsEvent =
                gpsEventJpaRepository.save(gpsEvent);

        return gpsEventMapper.toResponse(savedGpsEvent);

    }

}