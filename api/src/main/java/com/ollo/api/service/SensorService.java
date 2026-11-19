package com.ollo.api.service;

import com.ollo.api.dto.SensorResponseDto;
import com.ollo.api.dto.UpdateSensorLimitsRequestDto;
import com.ollo.api.exception.ResourceNotFoundException;

import java.math.BigDecimal;
import java.util.List;


/**
 * Servicio del catálogo de sensores. Proporciona la lista de sensores
 * configurados y el detalle de uno por su identificador. Lo usan el
 * panel de inicio y las pantallas de configuración del frontend.
 */
public interface SensorService{


       /**
     * Devuelve todos los sensores activos del sistema, ordenados por
     * tag. Útil para construir el panel de inicio y los selectores
     * del frontend.
     *
     * @return lista de sensores activos.
     */
    List<SensorResponseDto> getAllSensors();


        /**
     * Devuelve el detalle de un sensor por su identificador.
     *
     * @param id identificador numérico del sensor.
     * @return datos del sensor: tag, nombre, tipo, origen, unidad,
     *         rango de medida y límites de alarma.
     * @throws ResourceNotFoundException si no existe ningún sensor
     *         con ese identificador.
     */
    SensorResponseDto getSensorById(Integer id);
    /**
     * Actualiza los límites de alarma de un sensor y registra el cambio en la auditoría.
     *
     * @param id                           identificador del sensor a modificar.
     * @param updateSensorLimitsRequestDto nuevos límites de alarma (LL, L, H, HH).
     * @param username                     usuario que realiza el cambio.
     * @return datos del sensor ya actualizado.
     * @throws ResourceNotFoundException si no existe ningún sensor con ese id.
     * @throws InvalidRequestException   si los límites no son válidos (fuera del rango, sin orden ascendente o todos vacíos).
     */
    SensorResponseDto updateSensorLimits(Integer id, UpdateSensorLimitsRequestDto updateSensorLimitsRequestDto,String username);
}