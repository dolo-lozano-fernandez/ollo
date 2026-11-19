package com.ollo.api.controller;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ollo.api.dto.LoginRequestDto;
import com.ollo.api.dto.LoginResponseDto;
import com.ollo.api.dto.UserResponseDto;
import com.ollo.api.service.AuthService;

import jakarta.validation.Valid;

/**
 * Controlador REST de autenticación.
 *
 * Expone los endpoints bajo {@code /api/auth} para iniciar sesión y
 * consultar los datos del usuario autenticado.
 */
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    /**
     * Autentica a un usuario con sus credenciales y devuelve su token de acceso.
     *
     * @param loginRequestDto usuario y contraseña de acceso.
     * @return respuesta de acceso con el token JWT para autenticar las siguientes peticiones.
     */
    @PostMapping("/login")
    public LoginResponseDto login(@Valid @RequestBody LoginRequestDto loginRequestDto) {
        return authService.login(loginRequestDto);
    }


    /**
     * Devuelve los datos del usuario autenticado en la petición actual.
     *
     * @param authentication contexto de seguridad con el usuario actual, inyectado por Spring Security.
     * @return datos del usuario (usuario, nombre y rol), sin la contraseña.
     */
    @GetMapping("/me")
    public UserResponseDto me(Authentication authentication){
       return authService.getCurrentUser(authentication.getName());
    }

}
