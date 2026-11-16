package com.ollo.api.service;

import com.ollo.api.dto.ReadingPointResponseDto;
import com.ollo.api.dto.ReadingRequestDto;
import com.ollo.api.exception.ResourceNotFoundException;

import jakarta.validation.Valid;

import java.time.Instant;
import java.util.List;

/**
 * Servicio de ingesta de lecturas. Agrupa la recepción, validación y
 * guardado de las lecturas que envían los dispositivos o el simulador
 * por MQTT, así como la generación de las variables calculadas y las
 * alarmas que se derivan de ellas.
 */
public interface ReadingService {

      /**
     * Recibe un mensaje de telemetría de un dispositivo y guarda cada
     * una de sus lecturas en el histórico. Para cada lectura evalúa su
     * estado de alarma y crea, mantiene o cierra la alarma según
     * corresponda. Si el mensaje incluye una lectura de FT-101 con
     * calidad GOOD y caudal suficiente, también calcula RT-101
     * (tiempo de retención) y la guarda como una lectura más.
     *
     * @param dto cuerpo validado del mensaje: código del dispositivo,
     *            momento de las medidas y lista de lecturas por sensor.
     * @throws ResourceNotFoundException si el dispositivo o alguno de
     *         los sensores no existen, o si falta el parámetro
     *         {@code holding_tube_volume} al calcular RT-101.
     */
    void ingest(@Valid ReadingRequestDto dto);

    List<ReadingPointResponseDto> findHistory(String tag, Instant from, Instant to);
}
