package com.ollo.api.service;

import com.ollo.api.dto.SensorResponseDto;
import java.util.List;

public interface SensorService{

    List<SensorResponseDto> getAllSensors();
    SensorResponseDto getSensorById(Integer id);

}