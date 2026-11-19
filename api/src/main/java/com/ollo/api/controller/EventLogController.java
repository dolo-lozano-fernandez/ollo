package com.ollo.api.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ollo.api.dto.EventLogResponseDto;
import com.ollo.api.service.EventLogService;


/**
 * Controlador REST del registro de auditoría.
 *
 * Expone el endpoint bajo {@code /api/events} para consultar los eventos
 * del sistema (inicios de sesión, alarmas, cambios de configuración...),
 * reservado a supervisores y administradores.
 */
@RestController
@RequestMapping("/api/events")
public class EventLogController {

    private final EventLogService eventLogService;

    public EventLogController(EventLogService eventLogService) {
        this.eventLogService = eventLogService;
    }


    /**
     * Devuelve todos los eventos del registro de auditoría.
     *
     * @return lista de eventos ordenados del más reciente al más antiguo.
     */
    @GetMapping()
    public List<EventLogResponseDto> get() {
      return  eventLogService.getEvents();
    }



}
