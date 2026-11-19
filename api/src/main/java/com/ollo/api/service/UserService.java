package com.ollo.api.service;

import com.ollo.api.dto.CreateUserRequestDto;
import com.ollo.api.dto.CreateUserResponseDto;
/**
 * Servicio de gestión de usuarios.
 */
public interface UserService {

    /**
     * Crea un usuario nuevo (con la contraseña cifrada) y registra la acción en la auditoría.
     *
     * @param createUserRequestDto datos del usuario a crear.
     * @param actorUsername        usuario administrador que realiza la creación.
     * @return datos del usuario creado, sin la contraseña.
     * @throws com.ollo.api.exception.InvalidRequestException si ya existe un usuario con ese nombre.
     */
    CreateUserResponseDto createUser(CreateUserRequestDto createUserRequestDto, String actorUsername);
}