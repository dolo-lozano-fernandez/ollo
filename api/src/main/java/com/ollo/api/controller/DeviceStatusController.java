package com.ollo.api.controller;

import com.ollo.api.dto.DeviceStatusResponseDto;
import com.ollo.api.service.DeviceStatusService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/device")
public class DeviceStatusController {

    private final DeviceStatusService deviceStatusService;

    public DeviceStatusController(DeviceStatusService deviceStatusService) {
        this.deviceStatusService = deviceStatusService;
    }

    @GetMapping("/status")
    public DeviceStatusResponseDto getStatus() {
        return new DeviceStatusResponseDto(deviceStatusService.isOnline());
    }
}
