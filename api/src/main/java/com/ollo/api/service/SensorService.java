package com.ollo.api.service;

import com.ollo.api.dto.SensorDto;
import com.ollo.api.model.Sensor;
import com.ollo.api.repository.SensorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
@Service
public class SensorService {
    private final SensorRepository sensorRepository;
    public SensorService(SensorRepository sensorRepository){
        this.sensorRepository = sensorRepository;
    }

    @Transactional(readOnly = true)
    public List<SensorDto> findActive(){
        return sensorRepository.findByActiveTrueOrderByTagAsc().stream().map(SensorDto::from).toList();
    }


}
