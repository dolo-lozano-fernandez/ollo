package com.ollo.api.controller;

import com.ollo.api.dto.SensorDto;
import com.ollo.api.service.SensorService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/sensors")
public class SensorController {

    private final SensorService sensorService;

    public SensorController(SensorService sensorService){
        this.sensorService= sensorService;
    }
    @GetMapping
    public List<SensorDto> findActive(){
        return sensorService.findActive();
    }
}
