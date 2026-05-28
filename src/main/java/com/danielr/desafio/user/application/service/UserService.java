package com.danielr.desafio.user.application.service;

import com.danielr.desafio.shared.exception.BusinessException;
import com.danielr.desafio.user.application.dto.request.AssignVehicleRequest;
import com.danielr.desafio.user.application.dto.request.CreateUserRequest;
import com.danielr.desafio.user.application.dto.response.UserResponse;
import com.danielr.desafio.user.domain.model.User;
import com.danielr.desafio.user.domain.model.UserAssignVehicle;
import com.danielr.desafio.user.infrastructure.mapper.UserMapper;
import com.danielr.desafio.user.infrastructure.persistence.UserAssignVehicleJpaRepository;
import com.danielr.desafio.user.infrastructure.persistence.UserJpaRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
@Slf4j
public class UserService {

    private final UserJpaRepository userJpaRepository;

    private final UserMapper userMapper;

    private final UserAssignVehicleJpaRepository
            userVehicleAssignmentJpaRepository;

    public void assignVehicle(
            AssignVehicleRequest request
    ) {

        log.info(
                "Assigning vehicle {} to user {}",
                request.vehicleId(),
                request.userId()
        );

        UserAssignVehicle assignment =
                userMapper.toAssignmentEntity(request);

        userVehicleAssignmentJpaRepository.save(assignment);

    }

    public UserResponse save(
            CreateUserRequest request
    ) {

        log.info(
                "Saving user with dni {}",
                request.dni()
        );

        boolean existsDni =
                userJpaRepository.existsByDni(
                        request.dni()
                );

        if (existsDni) {

            throw new BusinessException(
                    "Dni already exists"
            );

        }

        User user =
                userMapper.toEntity(request);

        User savedUser =
                userJpaRepository.save(user);

        return userMapper.toResponse(savedUser);

    }

}