package com.danielr.desafio.user.application.dto.request;

import jakarta.validation.constraints.NotBlank;

public record CreateUserRequest(

        @NotBlank
        String dni,

        @NotBlank
        String lastname,

        @NotBlank
        String name

) {
}