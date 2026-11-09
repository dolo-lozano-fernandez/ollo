package com.ollo.api.dto;

import com.ollo.api.model.UserRole;

public class UserResponseDto {

    private final String username;
    private final String fullName;
    private final UserRole role;

    public UserResponseDto(String username, String fullName, UserRole role) {
        this.fullName = fullName;
        this.role = role;
        this.username = username;
    }

    public String getUsername() {
        return username;
    }

    public String getFullName() {
        return fullName;
    }

    public UserRole getRole() {
        return role;
    }

}
