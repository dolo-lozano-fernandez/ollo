package com.ollo.api.controller;


import com.ollo.api.dto.UserResponseDto;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import com.ollo.api.dto.CreateUserRequestDto;
import com.ollo.api.dto.CreateUserResponseDto;
import com.ollo.api.service.UserService;

import jakarta.validation.Valid;

/**
 * Controlador REST de la gestión de usuarios.
 *
 * Expone el endpoint bajo {@code /api/users} para crear o desactivar usuarios,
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
     * @throws com.ollo.api.exception.InvalidRequestException si ya existe un usuario con ese nombre.
     */
    @PostMapping()
    public ResponseEntity<CreateUserResponseDto> post(
            @Valid @RequestBody CreateUserRequestDto createUserRequestDto,
            Authentication authentication) {

        CreateUserResponseDto createUserResponseDto =
                userService.createUser(createUserRequestDto, authentication.getName());

        return ResponseEntity.status(201).body(createUserResponseDto);
    }

    /**
     * Desactiva el usuario indicado.
     *
     * @param authentication datos de autenticación del usuario que hace la petición
     * @param username nombre del usuario que se va a desactivar
     * @return respuesta 200 (OK) con los datos del usuario devueltos por el servicio
     */
    @PatchMapping("/{username}/deactivate")
    public ResponseEntity<UserResponseDto> deactivateUser(Authentication authentication, @PathVariable String username) {
        UserResponseDto userResponseDto = userService.deactivateUser(username,authentication.getName());
        return  ResponseEntity.status(200).body(userResponseDto);
    }
}
