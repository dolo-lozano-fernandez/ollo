package com.ollo.api.mapper;

import com.ollo.api.dto.SensorResponseDto;
import com.ollo.api.model.Sensor;
import org.springframework.stereotype.Component;


/**
 * Convierte la entidad {@link Sensor} en su DTO de salida
 * {@link SensorResponseDto} para los endpoints del catálogo de sensores.
 */
@Component
public class SensorMapper {

    public SensorResponseDto toResponseDto(Sensor sensor) {
        if (sensor == null) {
            return null;
        }

        String deviceName = null;
        if (sensor.getDevice() != null) {
            deviceName = sensor.getDevice().getName();
        }

        return new SensorResponseDto(
                sensor.getId(),
                sensor.getTag(),
                sensor.getName(),
                sensor.getType(),
                sensor.getSource(),
                sensor.getUnit(),
                deviceName,
                sensor.getRangeMin(),
                sensor.getRangeMax(),
                sensor.getLimitLl(),
                sensor.getLimitL(),
                sensor.getLimitH(),
                sensor.getLimitHh(),
                sensor.isActive()
        );
    }
}