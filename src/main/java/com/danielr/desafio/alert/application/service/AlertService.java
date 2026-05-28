package com.danielr.desafio.alert.application.service;

import com.danielr.desafio.alert.application.dto.request.CreateAlertRequest;
import com.danielr.desafio.alert.application.dto.response.AlertResponse;
import com.danielr.desafio.alert.domain.model.Alert;
import com.danielr.desafio.alert.infrastructure.mapper.AlertMapper;
import com.danielr.desafio.alert.infrastructure.persistence.AlertJpaRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;

@RequiredArgsConstructor
@Service
@Slf4j
public class AlertService {

    private final AlertJpaRepository alertJpaRepository;

    private final AlertMapper alertMapper;

    public List<AlertResponse> getLast24HoursAlerts() {

        log.info("Getting alerts generated in the last 24 hours");

        Instant last24Hours =
                Instant.now().minus(24, ChronoUnit.HOURS);

        List<Alert> alerts =
                alertJpaRepository
                        .findByCreatedAtAfterOrderByCreatedAtDesc(last24Hours);

        return alerts.stream()
                .map(alertMapper::toResponse)
                .toList();

    }

    public AlertResponse save(CreateAlertRequest request) {

        log.info(
                "Saving alert for gps event id: {}",
                request.gpsEventId()
        );

        Alert alert =
                alertMapper.toEntity(request);

        Alert savedAlert =
                alertJpaRepository.save(alert);

        return alertMapper.toResponse(savedAlert);

    }

}
