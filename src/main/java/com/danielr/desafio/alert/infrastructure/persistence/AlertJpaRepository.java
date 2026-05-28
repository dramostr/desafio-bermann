package com.danielr.desafio.alert.infrastructure.persistence;

import com.danielr.desafio.alert.domain.model.Alert;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public interface AlertJpaRepository extends JpaRepository<Alert, UUID> {

    List<Alert> findByCreatedAtAfterOrderByCreatedAtDesc(
            Instant createdAt
    );

}