package com.danielr.desafio.alert.infrastructure.mapper;

import com.danielr.desafio.alert.application.dto.request.CreateAlertRequest;
import com.danielr.desafio.alert.application.dto.response.AlertResponse;
import com.danielr.desafio.alert.domain.model.Alert;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class AlertMapper {

    public Alert toEntity(CreateAlertRequest request) {

        return Alert.builder()
                .alertType(request.alertType())
                .gpsEventId(request.gpsEventId())
                .message(request.message())
                .build();

    }

    public AlertResponse toResponse(Alert alert) {

        return AlertResponse.builder()
                .alertType(alert.getAlertType())
                .createdAt(alert.getCreatedAt())
                .gpsEventId(alert.getGpsEventId())
                .message(alert.getMessage())
                .build();

    }

}
