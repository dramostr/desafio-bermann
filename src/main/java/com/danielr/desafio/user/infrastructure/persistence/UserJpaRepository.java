package com.danielr.desafio.user.infrastructure.persistence;

import com.danielr.desafio.user.domain.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface UserJpaRepository extends JpaRepository<User, UUID> {

    boolean existsByDni(String dni);

}