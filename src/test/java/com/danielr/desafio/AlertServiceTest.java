package com.danielr.desafio;

import com.danielr.desafio.alert.application.dto.request.CreateAlertRequest;
import com.danielr.desafio.alert.application.dto.response.AlertResponse;
import com.danielr.desafio.alert.application.service.AlertService;
import com.danielr.desafio.alert.domain.enums.AlertType;
import com.danielr.desafio.alert.domain.model.Alert;
import com.danielr.desafio.alert.infrastructure.mapper.AlertMapper;
import com.danielr.desafio.alert.infrastructure.persistence.AlertJpaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AlertServiceTest {

    @Mock
    private AlertJpaRepository alertJpaRepository;
    @Mock
    private AlertMapper alertMapper;
    @InjectMocks
    private AlertService alertService;

    private UUID gpsEventId;
    private CreateAlertRequest request;
    private Alert alert;
    private AlertResponse alertResponse;

    @BeforeEach
    void setUp() {
        gpsEventId = UUID.randomUUID();

        // record: alertType, gpsEventId, message
        request = new CreateAlertRequest(
                AlertType.OVER_SPEED,
                gpsEventId,
                "Speed exceeded 120 km/h"
        );

        alert = Alert.builder()
                .id(UUID.randomUUID())
                .alertType(AlertType.OVER_SPEED)
                .gpsEventId(gpsEventId)
                .message("Speed exceeded 120 km/h")
                .build();

        alertResponse = AlertResponse.builder()
                .id(alert.getId())
                .alertType(AlertType.OVER_SPEED)
                .gpsEventId(gpsEventId)
                .message("Speed exceeded 120 km/h")
                .createdAt(Instant.now())
                .build();
    }

    @Test
    void save_shouldPersistAndReturnAlertResponse() {
        when(alertMapper.toEntity(request)).thenReturn(alert);
        when(alertJpaRepository.save(alert)).thenReturn(alert);
        when(alertMapper.toResponse(alert)).thenReturn(alertResponse);

        AlertResponse result = alertService.save(request);

        assertThat(result).isNotNull();
        assertThat(result.alertType()).isEqualTo(AlertType.OVER_SPEED);
        assertThat(result.gpsEventId()).isEqualTo(gpsEventId);
        verify(alertJpaRepository).save(alert);
    }

    @Test
    void save_shouldNotCallFindWhenSaving() {
        when(alertMapper.toEntity(request)).thenReturn(alert);
        when(alertJpaRepository.save(alert)).thenReturn(alert);
        when(alertMapper.toResponse(alert)).thenReturn(alertResponse);

        alertService.save(request);

        verify(alertJpaRepository, never())
                .findByCreatedAtAfterOrderByCreatedAtDesc(any());
    }

    @Test
    void getLast24HoursAlerts_shouldReturnAlertsFromLast24Hours() {
        when(alertJpaRepository.findByCreatedAtAfterOrderByCreatedAtDesc(any(Instant.class)))
                .thenReturn(List.of(alert));
        when(alertMapper.toResponse(alert)).thenReturn(alertResponse);

        List<AlertResponse> result = alertService.getLast24HoursAlerts();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).alertType()).isEqualTo(AlertType.OVER_SPEED);
        verify(alertJpaRepository).findByCreatedAtAfterOrderByCreatedAtDesc(any(Instant.class));
    }

    @Test
    void getLast24HoursAlerts_whenNoAlerts_shouldReturnEmptyList() {
        when(alertJpaRepository.findByCreatedAtAfterOrderByCreatedAtDesc(any(Instant.class)))
                .thenReturn(List.of());

        List<AlertResponse> result = alertService.getLast24HoursAlerts();

        assertThat(result).isEmpty();
    }
}
