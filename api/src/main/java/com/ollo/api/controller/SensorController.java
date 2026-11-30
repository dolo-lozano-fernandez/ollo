package com.ollo.api.controller;

import com.ollo.api.dto.SensorResponseDto;
import com.ollo.api.dto.UpdateSensorLimitsRequestDto;
import com.ollo.api.exception.ResourceNotFoundException;
import com.ollo.api.service.SensorService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * Controlador REST del catálogo de sensores.
 *
 * Expone los endpoints bajo {@code /api/sensors} para consultar los
 * sensores configurados en el sistema (temperatura, presión, caudal y
 * tiempo de retención) y el detalle de un sensor concreto.
 */

@RestController
@RequestMapping("/api/sensors")
public class SensorController {
    private final SensorService sensorService;

    public SensorController(SensorService sensorService){
        this.sensorService = sensorService;
    }


    /**
     * Devuelve el catálogo completo de sensores activos, ordenados por
     * tag. Lo usa el frontend para construir el panel de inicio y para
     * las pantallas de configuración.
     *
     * @return HTTP 200 con la lista de sensores activos.
     */
    @GetMapping
    public ResponseEntity<List<SensorResponseDto>> getAllSensors(){
        List<SensorResponseDto> sensors = sensorService.getAllSensors();

        return ResponseEntity.ok(sensors);
    }


    /**
     * Devuelve el detalle de un sensor por su identificador.
     *
     * @param id identificador numérico del sensor.
     * @return HTTP 200 con los datos del sensor: tag, nombre, tipo,
     *         origen, unidad, rango de medida y límites de alarma.
     * @throws ResourceNotFoundException si no existe ningún sensor con
     *         ese identificador.
     */
     @GetMapping("/{id}")
    public ResponseEntity<SensorResponseDto> getSensorById(@PathVariable("id") Integer id){
        SensorResponseDto sensors = sensorService.getSensorById(id);

        return ResponseEntity.ok(sensors);
    }

    /**
     * Actualiza los límites de alarma de un sensor y registra el cambio en la auditoría.
     *
     * @param id                           identificador del sensor a modificar.
     * @param updateSensorLimitsRequestDto nuevos límites de alarma (LL, L, H, HH).
     * @param authentication               contexto de seguridad con el usuario que realiza el cambio, inyectado por Spring Security.
     * @return datos del sensor ya actualizado.
     * @throws ResourceNotFoundException si no existe ningún sensor con ese id.
     * @throws com.ollo.api.exception.InvalidRequestException   si los límites no son válidos (fuera del rango del sensor, sin orden ascendente o todos vacíos).
     */

    @PutMapping("/{id}/limits")
    public SensorResponseDto updateSensorLimits(@PathVariable Integer id, @RequestBody UpdateSensorLimitsRequestDto updateSensorLimitsRequestDto, Authentication authentication) {
       return sensorService.updateSensorLimits(id, updateSensorLimitsRequestDto,authentication.getName());
    }

}
