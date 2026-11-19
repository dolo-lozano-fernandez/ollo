package com.ollo.api.service;

import com.ollo.api.dto.LoginRequestDto;
import com.ollo.api.dto.LoginResponseDto;
import com.ollo.api.dto.UserResponseDto;
/**
 * Servicio de autenticación: inicio de sesión y consulta del usuario actual.
 */
public interface AuthService {

    /**
     * Valida las credenciales y genera un token de acceso.
     *
     * @param loginRequestDto usuario y contraseña de acceso.
     * @return respuesta con el token JWT del usuario autenticado.
     * @throws org.springframework.security.core.AuthenticationException  si las credenciales no son válidas o el usuario está desactivado.
     */
    LoginResponseDto login(LoginRequestDto loginRequestDto);

    /**
     * Devuelve los datos del usuario autenticado a partir de su nombre.
     *
     * @param username nombre del usuario.
     * @return datos del usuario (sin la contraseña).
     *  * @throws ResourceNotFoundException si no existe un usuario con ese nombre.
     */

    UserResponseDto getCurrentUser(String username);
}
