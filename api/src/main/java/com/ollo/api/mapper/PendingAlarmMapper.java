package com.ollo.api.mapper;

import org.springframework.stereotype.Component;

import com.ollo.api.dto.PendingAlarmResponseDto;
import com.ollo.api.model.PendingAlarm;


/**
 * Convierte la entidad {@link PendingAlarm} de la vista
 * {@code v_pending_alarm} en su DTO de salida
 * {@link PendingAlarmResponseDto}.
 */
@Component 
public class PendingAlarmMapper {

    public PendingAlarmResponseDto toDto(PendingAlarm entity) {
        if (entity == null) {
            return null;
        }

        PendingAlarmResponseDto dto = new PendingAlarmResponseDto();
        dto.setAcknowledgedAt(entity.getAcknowledgedAt());
        dto.setClearedAt(entity.getClearedAt());
        dto.setId(entity.getId());
        dto.setLimitType(entity.getLimitType());
        dto.setLimitValue(entity.getLimitValue());
        dto.setMessage(entity.getMessage());
        dto.setPriority(entity.getPriority());
        dto.setRaisedAt(entity.getRaisedAt());
        dto.setSensorName(entity.getSensorName());
        dto.setState(entity.getState());
        dto.setTag(entity.getTag());
        dto.setTriggerValue(entity.getTriggerValue());
        dto.setUnit(entity.getUnit());
        return dto;
    }

}
