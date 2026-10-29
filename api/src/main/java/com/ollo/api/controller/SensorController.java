package com.ollo.api.controller;

import com.ollo.api.dto.SensorResponseDto;
import com.ollo.api.service.SensorServiceImpl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/sensors")
public class SensorController {
    private final SensorServiceImpl sensorSericeImp;

    public SensorController(SensorServiceImpl sensorSericeImp){
        this.sensorSericeImp = sensorSericeImp;
    }

    @GetMapping
    public ResponseEntity<List<SensorResponseDto>> getAllSensors(){
        List<SensorResponseDto> sensors = sensorSericeImp.getAllSensors();

        return ResponseEntity.ok(sensors);
    }

     @GetMapping("/{id}")
    public ResponseEntity<SensorResponseDto> getSensorById(@PathVariable("id") Integer id){
        SensorResponseDto sensors = sensorSericeImp.getSensorById(id);

        return ResponseEntity.ok(sensors);
    }

}
