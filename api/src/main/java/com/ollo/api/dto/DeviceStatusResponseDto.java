package com.ollo.api.dto;

/**
 * Estado de conexión del equipo de campo.
 *
 * {@code online} es {@code true} si el equipo está en línea y {@code false}
 * si está sin conexión.
 */
public class DeviceStatusResponseDto {
    private final boolean online;

    public DeviceStatusResponseDto(boolean online) {
        this.online = online;
    }

    public boolean isOnline() {
        return online;
    }
}
