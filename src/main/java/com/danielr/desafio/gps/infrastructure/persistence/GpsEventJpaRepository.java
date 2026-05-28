package com.danielr.desafio.gps.infrastructure.persistence;

import com.danielr.desafio.gps.domain.model.GpsEvent;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface GpsEventJpaRepository extends JpaRepository<GpsEvent, UUID> {

    List<GpsEvent> findTop50ByVehicleIdOrderByEventTimestampDesc(
            UUID vehicleId
    );

}