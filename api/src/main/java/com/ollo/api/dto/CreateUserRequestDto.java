package com.ollo.api.dto;

import com.ollo.api.model.UserRole;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;


/**
 * Datos de entrada para crear un usuario.
 *
 * El usuario, la contraseña y el nombre completo son obligatorios; el correo
 * es opcional.
 */
public class CreateUserRequestDto {

    @NotBlank
    private String userName;
    /** Contraseña en claro; el servicio la cifra con BCrypt antes de guardarla. */
    @NotBlank
    private String password;
    @NotBlank
    private String fullName;
    private String email;
    @NotNull
    private UserRole role;

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public UserRole getRole() {
        return role;
    }

    public void setRole(UserRole role) {
        this.role = role;
    }
}
