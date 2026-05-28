package com.danielr.desafio;

import com.danielr.desafio.shared.exception.BusinessException;
import com.danielr.desafio.vehicle.application.dto.request.CreateVehicleRequest;
import com.danielr.desafio.vehicle.application.dto.response.VehicleResponse;
import com.danielr.desafio.vehicle.application.service.VehicleService;
import com.danielr.desafio.vehicle.domain.model.Vehicle;
import com.danielr.desafio.vehicle.infrastructure.mapper.VehicleMapper;
import com.danielr.desafio.vehicle.infrastructure.persistence.VehicleJpaRepository;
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
class VehicleServiceTest {

    @Mock
    private VehicleJpaRepository vehicleJpaRepository;
    @Mock
    private VehicleMapper vehicleMapper;
    @InjectMocks
    private VehicleService vehicleService;

    private CreateVehicleRequest request;
    private Vehicle vehicle;
    private VehicleResponse vehicleResponse;

    @BeforeEach
    void setUp() {
        // record: brand, licensePlate, odometer, year
        request = new CreateVehicleRequest("Toyota", "ABC-123", 0.0, 2022);

        vehicle = Vehicle.builder()
                .id(UUID.randomUUID())
                .brand("Toyota")
                .licensePlate("ABC-123")
                .odometer(0.0)
                .year(2022)
                .build();

        vehicleResponse = VehicleResponse.builder()
                .id(vehicle.getId())
                .brand("Toyota")
                .licensePlate("ABC-123")
                .odometer(0.0)
                .year(2022)
                .createdAt(Instant.now())
                .build();
    }

    @Test
    void save_whenLicensePlateIsNew_shouldReturnVehicleResponse() {
        when(vehicleJpaRepository.existsByLicensePlate("ABC-123")).thenReturn(false);
        when(vehicleMapper.toEntity(request)).thenReturn(vehicle);
        when(vehicleJpaRepository.save(vehicle)).thenReturn(vehicle);
        when(vehicleMapper.toResponse(vehicle)).thenReturn(vehicleResponse);

        VehicleResponse result = vehicleService.save(request);

        assertThat(result).isNotNull();
        assertThat(result.licensePlate()).isEqualTo("ABC-123");
        assertThat(result.brand()).isEqualTo("Toyota");
        verify(vehicleJpaRepository).save(vehicle);
    }

    @Test
    void save_whenLicensePlateAlreadyExists_shouldThrowBusinessException() {
        when(vehicleJpaRepository.existsByLicensePlate("ABC-123")).thenReturn(true);

        assertThatThrownBy(() -> vehicleService.save(request))
                .isInstanceOf(BusinessException.class)
                .hasMessage("License plate already exists");

        verify(vehicleJpaRepository, never()).save(any());
    }
}
