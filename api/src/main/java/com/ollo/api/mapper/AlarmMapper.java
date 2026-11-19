package com.ollo.api.mapper;

import com.ollo.api.dto.AlarmHistoryResponseDto;
import com.ollo.api.model.Alarm;
import com.ollo.api.model.Sensor;
import org.springframework.stereotype.Component;
/**
 * Convierte entidades {@code Alarm} en los DTO de salida de las alarmas.
 */
@Component
public class AlarmMapper {
    /**
     * Transforma una alarma en su DTO para el histórico.
     *
     * @param alarm alarma a convertir.
     * @return DTO con los datos de la alarma; {@code acknowledgedBy} es {@code null} si todavía no se ha reconocido.
     */
    public AlarmHistoryResponseDto toHistory(Alarm alarm){
        Sensor sensor = alarm.getSensor();
        String acknowledgedBy = alarm.getAcknowledgedBy() != null
                ? alarm.getAcknowledgedBy().getUserName()
                : null;

        return new AlarmHistoryResponseDto(
                sensor.getName(),
                sensor.getUnit(),
                alarm.getLimitType(),
                alarm.getPriority(),
                alarm.getMessage(),
                alarm.getTriggerValue(),
                alarm.getLimitValue(),
                alarm.getRaisedAt(),
                alarm.getClearedAt(),
                alarm.getAcknowledgedAt(),
                acknowledgedBy,
                alarm.getAckComment(),
                sensor.getTag()
        );
    }
}
