package com.danielr.desafio.user.infrastructure.mapper;

import com.danielr.desafio.user.application.dto.request.AssignVehicleRequest;
import com.danielr.desafio.user.application.dto.request.CreateUserRequest;
import com.danielr.desafio.user.application.dto.response.UserResponse;
import com.danielr.desafio.user.domain.model.User;
import com.danielr.desafio.user.domain.model.UserAssignVehicle;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class UserMapper {

    public UserAssignVehicle toAssignmentEntity(
            AssignVehicleRequest request
    ) {

        return UserAssignVehicle.builder()
                .userId(request.userId())
                .vehicleId(request.vehicleId())
                .build();

    }

    public User toEntity(
            CreateUserRequest request
    ) {

        return User.builder()
                .dni(request.dni())
                .lastname(request.lastname())
                .name(request.name())
                .build();

    }

    public UserResponse toResponse(
            User user
    ) {

        return UserResponse.builder()
                .createdAt(user.getCreatedAt())
                .dni(user.getDni())
                .lastname(user.getLastname())
                .name(user.getName())
                .build();

    }

}