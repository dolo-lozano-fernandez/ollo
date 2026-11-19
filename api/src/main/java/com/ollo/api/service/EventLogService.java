package com.ollo.api.service;

import java.util.List;

import com.ollo.api.dto.EventLogResponseDto;
import com.ollo.api.model.AppUser;
import com.ollo.api.model.Device;
import com.ollo.api.model.EventType;
/**
 * Servicio del registro de auditoría: apunta eventos y los consulta.
 */
public interface EventLogService {
    /**
     * Registra un evento en la auditoría con el momento actual.
     *
     * @param eventType   tipo de evento.
     * @param description descripción del evento.
     * @param user        usuario asociado, o {@code null} si no aplica.
     * @param device      equipo asociado, o {@code null} si no aplica.
     */
    void log(EventType eventType, String description, AppUser user, Device device);

    /**
     * Devuelve todos los eventos del registro de auditoría.
     *
     * @return lista de eventos ordenados del más reciente al más antiguo.
     */
    List<EventLogResponseDto> getEvents();

}
