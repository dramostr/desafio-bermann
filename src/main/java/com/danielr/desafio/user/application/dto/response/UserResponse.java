package com.danielr.desafio.user.application.dto.response;

import lombok.Builder;

import java.time.Instant;
import java.util.UUID;

@Builder
public record UserResponse(

        Instant createdAt,
        String dni,
        UUID id,
        String lastname,
        String name

) {
}