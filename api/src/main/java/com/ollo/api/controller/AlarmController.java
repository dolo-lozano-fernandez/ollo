package com.ollo.api.controller;

import java.lang.reflect.InaccessibleObjectException;
import java.time.Instant;
import java.util.List;

import com.ollo.api.dto.AlarmHistoryResponseDto;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import com.ollo.api.dto.AcknowledgeAlarmRequestDto;
import com.ollo.api.dto.PendingAlarmResponseDto;
import com.ollo.api.exception.ResourceNotFoundException;
import com.ollo.api.service.AlarmService;

import jakarta.validation.Valid;

/**
 * Controlador REST de las alarmas de proceso.
 *
 * Expone los endpoints bajo {@code /api/alarms} para consultar las
 * alarmas que el operador debe ver en pantalla y para registrar su
 * reconocimiento.
 */

@RestController
@RequestMapping("/api/alarms")
public class AlarmController {

    private final AlarmService alarmService;

    public AlarmController(AlarmService alarmService) {
        this.alarmService = alarmService;
    }

    /**
     * Devuelve las alarmas que el operador debe ver en pantalla: las
     * activas, y las ya finalizadas pero aún sin reconocer, ordenadas de
     * la más reciente a la más antigua.
     *
     * @return HTTP 200 con la lista de alarmas pendientes (lista vacía si
     *         no hay ninguna).
     */
    @GetMapping("/pending")
    public ResponseEntity<List<PendingAlarmResponseDto>> findPending() {
        List<PendingAlarmResponseDto> alarms = alarmService.findPending();
        return ResponseEntity.ok(alarms);
    }


    /**
     * Marca una alarma como reconocida por un operador. El reconocimiento
     * queda registrado con el usuario, el momento y un comentario opcional,
     * y no se permite reconocer dos veces la misma alarma.
     *
     * @param id  identificador de la alarma a reconocer.
     * @param dto cuerpo de la petición con un comentario opcional del
     *            operador (máximo 255 caracteres).
     * @return HTTP 204 sin cuerpo si el reconocimiento se registró
     *         correctamente.
     * @throws ResourceNotFoundException si la alarma o el usuario admin no
     *         existen.
     */
    @PostMapping("/{id}/acknowledge")
    public ResponseEntity<Void> acknowledge(@PathVariable Long id, @RequestBody @Valid AcknowledgeAlarmRequestDto dto,Authentication authentication){
        
        alarmService.acknowledge(id, dto.getComment(),authentication.getName());
        return ResponseEntity.noContent().build();

    }

    @GetMapping()
    public List<AlarmHistoryResponseDto> findHistory(@RequestParam Instant from,@RequestParam Instant to){
       return alarmService.findHistory(from,to);
    }
}
