package com.ollo.api.service;

import com.ollo.api.dto.LatestReadingResponseDto;
import com.ollo.api.model.Sensor;

import java.time.Instant;
import java.util.List;

/**
 * Servicio de últimas lecturas de los sensores. Proporciona la
 * instantánea que alimenta el panel de inicio del frontend.
 */
public interface LatestReadingService {

    /**
     * Devuelve el último valor registrado de cada sensor activo. El
     * panel de inicio consulta este método cada segundo para mostrar
     * los valores en tiempo real.
     *
     * @return lista con el último valor de cada sensor activo
     *         (tag, nombre, tipo, unidad, valor, calidad y momento).
     */
    List<LatestReadingResponseDto> findLatest();

}
