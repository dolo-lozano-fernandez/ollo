package com.ollo.api.dto;
/**
 * Respuesta del inicio de sesión.
 *
 * Contiene el token JWT con el que autenticar las siguientes peticiones.
 */
public class LoginResponseDto {

    private final  String token;

    public LoginResponseDto(String token) {
        this.token = token;
    }

    public String getToken() {
        return token;
    }

}
