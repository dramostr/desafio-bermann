package com.danielr.desafio.user.infrastructure.controller;

import com.danielr.desafio.user.application.dto.request.AssignVehicleRequest;
import com.danielr.desafio.user.application.dto.request.CreateUserRequest;
import com.danielr.desafio.user.application.dto.response.UserResponse;
import com.danielr.desafio.user.application.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
@RestController
public class UserController {

    private final UserService userService;

    @PostMapping("/assign-vehicle")
    @ResponseStatus(HttpStatus.CREATED)
    public void assignVehicle(
            @RequestBody
            @Valid
            AssignVehicleRequest request
    ) {

        userService.assignVehicle(request);

    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponse save(
            @RequestBody
            @Valid
            CreateUserRequest request
    ) {

        return userService.save(request);

    }

}