package com.danielr.desafio.user.infrastructure.persistence;

import com.danielr.desafio.user.domain.model.UserAssignVehicle;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface UserAssignVehicleJpaRepository extends JpaRepository<UserAssignVehicle, UUID> {

    List<UserAssignVehicle> findByUserId(
            UUID userId
    );

}