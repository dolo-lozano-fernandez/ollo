package com.ollo.api.mapper;

import com.ollo.api.dto.EventLogResponseDto;
import com.ollo.api.model.EventLog;
import org.springframework.stereotype.Component;
/**
 * Convierte entidades {@code EventLog} en el DTO de salida del registro de auditoría.
 */
@Component
public class EventLogMapper {
    /**
     * Transforma un evento en su DTO de salida.
     *
     * @param eventLog evento a convertir.
     * @return DTO del evento; {@code username} y {@code deviceName} son {@code null} cuando el evento no tiene usuario o equipo asociado.
     */
    public EventLogResponseDto toDto(EventLog eventLog) {
        String username = eventLog.getUser() != null ? eventLog.getUser().getUserName() : null;
        String deviceName = eventLog.getDevice() != null ? eventLog.getDevice().getName() : null;

        return new EventLogResponseDto(
                eventLog.getId(),
                eventLog.getOccurredAt(),
                eventLog.getEventType(),
                eventLog.getDescription(),
                username,
                deviceName
        );
    }
}