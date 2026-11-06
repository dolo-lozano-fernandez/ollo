package com.ollo.api.service;

import com.ollo.api.exception.ResourceNotFoundException;
import com.ollo.api.mapper.SensorMapper;
import com.ollo.api.model.Sensor;
import com.ollo.api.dto.SensorResponseDto;
import com.ollo.api.repository.SensorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;


/**
 * Implementación por defecto de {@link SensorService}. Lee los
 * sensores directamente de la tabla {@code sensor}.
 */
@Service
public class SensorServiceImpl implements SensorService {

    private final SensorRepository sensorRepository;
    private final SensorMapper sensorMapper;

    public SensorServiceImpl(SensorRepository sensorRepository,SensorMapper sensorMapper){
        this.sensorRepository = sensorRepository;
        this.sensorMapper = sensorMapper;
    }

    @Override
    @Transactional(readOnly = true)
    public List<SensorResponseDto> getAllSensors(){
       List<Sensor> sensors =  sensorRepository.findByActiveTrueOrderByTagAsc();
        List<SensorResponseDto>  sensorsResponse = new ArrayList<>();
       for(Sensor sensor : sensors){
        sensorsResponse.add(sensorMapper.toResponseDto(sensor));
       }

       return sensorsResponse;
        
     }



     @Override
     @Transactional(readOnly = true)
    public SensorResponseDto getSensorById(Integer id){
        Sensor sensor = sensorRepository.findById(id).orElse(null);

        if(sensor == null){
            throw new ResourceNotFoundException("Sensor not found with id: " + id);
        }

        return sensorMapper.toResponseDto(sensor);

        
    }


}
