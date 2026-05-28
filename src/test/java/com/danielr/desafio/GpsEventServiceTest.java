package com.danielr.desafio;

import com.danielr.desafio.gps.application.dto.request.CreateGpsEventsRequest;
import com.danielr.desafio.gps.application.dto.response.GpsEventResponse;
import com.danielr.desafio.gps.application.service.GpsEventService;
import com.danielr.desafio.gps.domain.enums.EventType;
import com.danielr.desafio.gps.domain.model.GpsEvent;
import com.danielr.desafio.gps.infrastructure.mapper.GpsEventMapper;
import com.danielr.desafio.gps.infrastructure.persistence.GpsEventJpaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class GpsEventServiceTest {

    @Mock
    private GpsEventJpaRepository gpsEventJpaRepository;
    @Mock
    private GpsEventMapper gpsEventMapper;
    @InjectMocks
    private GpsEventService gpsEventService;

    private UUID vehicleId;
    private CreateGpsEventsRequest validRequest;
    private GpsEvent gpsEvent;
    private GpsEventResponse gpsEventResponse;

    @BeforeEach
    void setUp() {
        vehicleId = UUID.randomUUID();

        // record: batteryLevel, engineStatus, eventTimestamp, eventType,
        //         latitude, longitude, speed, vehicleId (String)
        validRequest = new CreateGpsEventsRequest(
                85, true,
                Instant.now().minusSeconds(60),
                EventType.POSITION,
                -33.4489, -70.6693,
                60, vehicleId.toString()
        );

        gpsEvent = GpsEvent.builder()
                .id(UUID.randomUUID())
                .vehicleId(vehicleId)
                .latitude(-33.4489)
                .longitude(-70.6693)
                .vehicleSpeed(60)
                .engineStatus(true)
                .batteryLevel(85)
                .eventType(EventType.POSITION)
                .eventTimestamp(validRequest.eventTimestamp())
                .build();

        gpsEventResponse = GpsEventResponse.builder()
                .id(gpsEvent.getId())
                .vehicleId(vehicleId)
                .latitude(-33.4489)
                .longitude(-70.6693)
                .vehicleSpeed(60)
                .engineStatus(true)
                .batteryLevel(85)
                .eventType(EventType.POSITION)
                .eventTimestamp(validRequest.eventTimestamp())
                .createdAt(Instant.now())
                .build();
    }

    @Test
    void save_whenTimestampIsValid_shouldReturnGpsEventResponse() {
        when(gpsEventMapper.toEntity(validRequest)).thenReturn(gpsEvent);
        when(gpsEventJpaRepository.save(gpsEvent)).thenReturn(gpsEvent);
        when(gpsEventMapper.toResponse(gpsEvent)).thenReturn(gpsEventResponse);

        GpsEventResponse result = gpsEventService.save(validRequest);

        assertThat(result).isNotNull();
        assertThat(result.vehicleId()).isEqualTo(vehicleId);
        assertThat(result.eventType()).isEqualTo(EventType.POSITION);
        verify(gpsEventJpaRepository).save(gpsEvent);
    }

    @Test
    void save_whenTimestampIsFuture_shouldThrowIllegalArgumentException() {
        CreateGpsEventsRequest futureRequest = new CreateGpsEventsRequest(
                85, true,
                Instant.now().plusSeconds(3600),
                EventType.POSITION,
                -33.4489, -70.6693,
                60, vehicleId.toString()
        );

        assertThatThrownBy(() -> gpsEventService.save(futureRequest))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Event timestamp cannot be future");

        verify(gpsEventJpaRepository, never()).save(any());
    }

    @Test
    void getLast50EventsByVehicleId_shouldReturnList() {
        when(gpsEventJpaRepository.findTop50ByVehicleIdOrderByEventTimestampDesc(vehicleId))
                .thenReturn(List.of(gpsEvent));
        when(gpsEventMapper.toResponse(gpsEvent)).thenReturn(gpsEventResponse);

        List<GpsEventResponse> result = gpsEventService.getLast50EventsByVehicleId(vehicleId);

        assertThat(result).hasSize(1);
        assertThat(result.get(0).vehicleId()).isEqualTo(vehicleId);
    }

    @Test
    void getLast50EventsByVehicleId_whenNoEvents_shouldReturnEmptyList() {
        when(gpsEventJpaRepository.findTop50ByVehicleIdOrderByEventTimestampDesc(vehicleId))
                .thenReturn(List.of());

        List<GpsEventResponse> result = gpsEventService.getLast50EventsByVehicleId(vehicleId);

        assertThat(result).isEmpty();
    }
}
