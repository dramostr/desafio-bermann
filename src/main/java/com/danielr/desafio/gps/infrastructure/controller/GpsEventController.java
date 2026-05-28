package com.danielr.desafio.gps.infrastructure.controller;

import com.danielr.desafio.gps.application.dto.request.CreateGpsEventsRequest;
import com.danielr.desafio.gps.application.dto.response.GpsEventResponse;
import com.danielr.desafio.gps.application.service.GpsEventService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RequestMapping("/api/v1/gps-events")
@RequiredArgsConstructor
@RestController
public class GpsEventController {

    private final GpsEventService gpsEventService;

    @GetMapping("/vehicle/{vehicleId}")
    public List<GpsEventResponse> getLast50EventsByVehicleId(
            @PathVariable
            UUID vehicleId
    ) {

        return gpsEventService
                .getLast50EventsByVehicleId(vehicleId);

    }

    @PostMapping
    @ResponseStatus(HttpStatus.ACCEPTED)
    public GpsEventResponse save(
            @RequestBody
            @Valid
            CreateGpsEventsRequest request
    ) {

        return gpsEventService.save(request);

    }

}