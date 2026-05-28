package com.danielr.desafio;

import com.danielr.desafio.shared.exception.BusinessException;
import com.danielr.desafio.user.application.dto.request.AssignVehicleRequest;
import com.danielr.desafio.user.application.dto.request.CreateUserRequest;
import com.danielr.desafio.user.application.dto.response.UserResponse;
import com.danielr.desafio.user.application.service.UserService;
import com.danielr.desafio.user.domain.model.User;
import com.danielr.desafio.user.domain.model.UserAssignVehicle;
import com.danielr.desafio.user.infrastructure.mapper.UserMapper;
import com.danielr.desafio.user.infrastructure.persistence.UserAssignVehicleJpaRepository;
import com.danielr.desafio.user.infrastructure.persistence.UserJpaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;
import java.util.UUID;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserJpaRepository userJpaRepository;
    @Mock
    private UserMapper userMapper;
    @Mock
    private UserAssignVehicleJpaRepository userVehicleAssignmentJpaRepository;
    @InjectMocks
    private UserService userService;

    private CreateUserRequest createRequest;
    private User user;
    private UserResponse userResponse;

    @BeforeEach
    void setUp() {
        // record: dni, lastname, name
        createRequest = new CreateUserRequest("12345678", "Ramirez", "Daniel");

        user = User.builder()
                .id(UUID.randomUUID())
                .dni("12345678")
                .lastname("Ramirez")
                .name("Daniel")
                .build();

        userResponse = UserResponse.builder()
                .id(user.getId())
                .dni("12345678")
                .lastname("Ramirez")
                .name("Daniel")
                .createdAt(Instant.now())
                .build();
    }

    @Test
    void save_whenDniIsNew_shouldReturnUserResponse() {
        when(userJpaRepository.existsByDni("12345678")).thenReturn(false);
        when(userMapper.toEntity(createRequest)).thenReturn(user);
        when(userJpaRepository.save(user)).thenReturn(user);
        when(userMapper.toResponse(user)).thenReturn(userResponse);

        UserResponse result = userService.save(createRequest);

        assertThat(result).isNotNull();
        assertThat(result.dni()).isEqualTo("12345678");
        assertThat(result.name()).isEqualTo("Daniel");
        verify(userJpaRepository).save(user);
    }

    @Test
    void save_whenDniAlreadyExists_shouldThrowBusinessException() {
        when(userJpaRepository.existsByDni("12345678")).thenReturn(true);

        assertThatThrownBy(() -> userService.save(createRequest))
                .isInstanceOf(BusinessException.class)
                .hasMessage("Dni already exists");

        verify(userJpaRepository, never()).save(any());
    }

    @Test
    void assignVehicle_shouldSaveAssignment() {
        // record: userId, vehicleId
        AssignVehicleRequest request = new AssignVehicleRequest(
                UUID.randomUUID(), UUID.randomUUID()
        );
        UserAssignVehicle assignment = UserAssignVehicle.builder()
                .userId(request.userId())
                .vehicleId(request.vehicleId())
                .build();

        when(userMapper.toAssignmentEntity(request)).thenReturn(assignment);

        userService.assignVehicle(request);

        verify(userVehicleAssignmentJpaRepository).save(assignment);
    }
}
