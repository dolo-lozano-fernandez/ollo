package com.ollo.api.controller;

import com.ollo.api.dto.DeviceStatusResponseDto;
import com.ollo.api.service.DeviceStatusService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controlador REST del estado de conexión del equipo de campo.
 *
 * Expone el endpoint bajo {@code /api/device} para consultar si el equipo
 * está en línea, según el último estado recibido por MQTT (Last Will).
 */
@RestController
@RequestMapping("/api/device")
public class DeviceStatusController {

    private final DeviceStatusService deviceStatusService;

    public DeviceStatusController(DeviceStatusService deviceStatusService) {
        this.deviceStatusService = deviceStatusService;
    }

    /**
     * Indica si el equipo de campo está en línea en este momento.
     *
     * @return estado de conexión actual del equipo (en línea o sin conexión).
     */

    @GetMapping("/status")
    public DeviceStatusResponseDto getStatus() {
        return new DeviceStatusResponseDto(deviceStatusService.isOnline());
    }
}
