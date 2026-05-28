package com.danielr.desafio.shared.response;

import lombok.Builder;

import java.time.Instant;

@Builder
public record ApiResponse<T>(

        Instant timestamp,
        T data,
        String message

) {
}