package com.ollo.api.dto;

public class DeviceStatusResponseDto {
    private final boolean online;

    public DeviceStatusResponseDto(boolean online) {
        this.online = online;
    }

    public boolean isOnline() {
        return online;
    }
}
