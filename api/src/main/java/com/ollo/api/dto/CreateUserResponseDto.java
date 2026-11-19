package com.ollo.api.dto;

import com.ollo.api.model.UserRole;

/**
 * Datos de salida de un usuario recién creado.
 *
 * Devuelve el usuario, el nombre y el rol, sin exponer nunca la contraseña.
 */
public class CreateUserResponseDto {

    private final String userName;
    private final String fullName;
    private final UserRole role;

    public CreateUserResponseDto(String userName, String fullName, UserRole role) {
        this.userName = userName;
        this.fullName = fullName;
        this.role = role;
    }

    public String getUserName() {
        return userName;
    }

    public String getFullName() {
        return fullName;
    }

    public UserRole getRole() {
        return role;
    }
}
