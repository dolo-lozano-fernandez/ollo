package com.ollo.api.service;

import com.ollo.api.dto.UpdateSensorLimitsRequestDto;
import com.ollo.api.exception.InvalidRequestException;
import com.ollo.api.exception.ResourceNotFoundException;
import com.ollo.api.mapper.SensorMapper;
import com.ollo.api.model.AppUser;
import com.ollo.api.model.EventType;
import com.ollo.api.model.Sensor;
import com.ollo.api.dto.SensorResponseDto;
import com.ollo.api.repository.AppUserRepository;
import com.ollo.api.repository.SensorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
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
    private final AppUserRepository appUserRepository;
    private final EventLogService eventLogService;


    public SensorServiceImpl(SensorRepository sensorRepository, SensorMapper sensorMapper, AppUserRepository appUserRepository, EventLogService eventLogService) {
        this.sensorRepository = sensorRepository;
        this.sensorMapper = sensorMapper;
        this.appUserRepository = appUserRepository;
        this.eventLogService = eventLogService;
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

    @Override
    @Transactional
    public SensorResponseDto updateSensorLimits(Integer id, UpdateSensorLimitsRequestDto updateSensorLimitsRequestDto,String username) {
        Sensor sensor = sensorRepository.findById(id).orElse(null);

        if(sensor == null){
            throw new ResourceNotFoundException("Sensor not found with id: " + id);
        }

        validateLimits(sensor,updateSensorLimitsRequestDto);

        sensor.setLimitH(updateSensorLimitsRequestDto.getLimitH());
        sensor.setLimitHh(updateSensorLimitsRequestDto.getLimitHh());
        sensor.setLimitL(updateSensorLimitsRequestDto.getLimitL());
        sensor.setLimitLl(updateSensorLimitsRequestDto.getLimitLl());

        AppUser user = appUserRepository.findByUserName(username).orElseThrow();

        sensorRepository.save(sensor);

        eventLogService.log(EventType.SYSTEM_CONFIG_CHANGE,"Actualizó los límites de " + sensor.getTag(),user,sensor.getDevice());

        return sensorMapper.toResponseDto(sensor);
    }

    /**
     * Valida los límites de alarma antes de guardarlos: que al menos uno venga,
     * que cada uno esté dentro del rango del instrumento y que vayan en orden
     * ascendente estricto (LL &lt; L &lt; H &lt; HH), saltándose los nulos.
     *
     * @param sensor sensor sobre el que se validan (aporta el rango).
     * @param dto    nuevos límites a validar.
     * @throws InvalidRequestException si los cuatro vienen vacíos, si alguno está fuera del rango o si no van en orden ascendente.
     */

    private void validateLimits(Sensor sensor, UpdateSensorLimitsRequestDto dto){
        List<BigDecimal> limites = new ArrayList<>();

        limites.add(dto.getLimitLl());
        limites.add(dto.getLimitL());
        limites.add(dto.getLimitH());
        limites.add(dto.getLimitHh());

        BigDecimal anterior = null;

        if (dto.getLimitLl() == null && dto.getLimitL() == null && dto.getLimitH() == null && dto.getLimitHh() == null) {
            throw new InvalidRequestException("At least one alarm limit is required");
        }
        for (BigDecimal limite:limites){
            if(limite == null){
                continue;
            }

            if(limite.compareTo(sensor.getRangeMin()) < 0  || limite.compareTo(sensor.getRangeMax()) > 0){

                throw  new InvalidRequestException("Value " + limite + " is out of the sensor range (" + sensor.getRangeMin() + " to " + sensor.getRangeMax() + " " + sensor.getUnit() + ")");
            }

            if(anterior != null){
               if( limite.compareTo(anterior)<=0){
                   throw  new InvalidRequestException("Limits must be in ascending order: LL < L < H < HH");
               }

            }
            anterior = limite;
        }
    }
}
