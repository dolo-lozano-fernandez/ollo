package com.ollo.api.mapper;

import com.ollo.api.dto.LatestReadingResponseDto;
import com.ollo.api.model.AlarmState;
import com.ollo.api.model.LatestReading; // Importa tu entidad con su nombre correcto
import org.springframework.stereotype.Component;


/**
 * Convierte la entidad {@link LatestReading} de la vista
 * {@code v_latest_reading} en su DTO de salida
 * {@link LatestReadingResponseDto}.
 */
@Component
public class LatestReadingMapper {

    public LatestReadingResponseDto toDto(LatestReading entity, AlarmState alarmState) {
        if (entity == null) {
            return null;
        }

        LatestReadingResponseDto dto = new LatestReadingResponseDto();
        dto.setSensorId(entity.getSensorId());
        dto.setTag(entity.getTag());
        dto.setName(entity.getName());
        dto.setType(entity.getType());
        dto.setSource(entity.getSource());
        dto.setUnit(entity.getUnit());
        dto.setDeviceCode(entity.getDeviceCode());
        dto.setOnline(entity.getOnline());
        dto.setMeasuredValue(entity.getMeasuredValue());
        dto.setQuality(entity.getQuality());
        dto.setMeasuredAt(entity.getMeasuredAt());
        dto.setAlarmState(alarmState);
        return dto;
    }
}