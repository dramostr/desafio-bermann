package com.danielr.desafio.alert.infrastructure.controller;

import com.danielr.desafio.alert.application.dto.request.CreateAlertRequest;
import com.danielr.desafio.alert.application.dto.response.AlertResponse;
import com.danielr.desafio.alert.application.service.AlertService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/api/v1/alerts")
@RequiredArgsConstructor
@RestController
public class AlertController {

    private final AlertService alertService;

    @GetMapping("/last-24-hours")
    public List<AlertResponse> getLast24HoursAlerts() {

        return alertService.getLast24HoursAlerts();

    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AlertResponse save(
            @RequestBody
            @Valid
            CreateAlertRequest request
    ) {

        return alertService.save(request);

    }

}
