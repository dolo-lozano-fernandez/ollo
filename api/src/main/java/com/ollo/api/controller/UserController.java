package com.ollo.api.controller;


import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ollo.api.dto.CreateUserRequestDto;
import com.ollo.api.dto.CreateUserResponseDto;
import com.ollo.api.service.UserService;

import jakarta.validation.Valid;

/**
 * Controlador REST de la gestión de usuarios.
 *
 * Expone el endpoint bajo {@code /api/users} para crear usuarios,
 * reservado a administradores.
 */
@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;


    public UserController(UserService userService) {
        this.userService = userService;
    }


    /**
     * Crea un usuario nuevo y registra la acción en la auditoría.
     *
     * @param createUserRequestDto datos del usuario a crear (usuario, contraseña, nombre y rol).
     * @param authentication       contexto de seguridad con el administrador que crea el usuario, inyectado por Spring Security.
     * @return respuesta 201 con los datos del usuario creado, sin la contraseña.
     * @throws InvalidRequestException si ya existe un usuario con ese nombre.
     */
    @PostMapping()
    public ResponseEntity<CreateUserResponseDto> post(
            @Valid @RequestBody CreateUserRequestDto createUserRequestDto,
            Authentication authentication) {

        CreateUserResponseDto createUserResponseDto =
                userService.createUser(createUserRequestDto, authentication.getName());

        return ResponseEntity.status(201).body(createUserResponseDto);
    }
}
