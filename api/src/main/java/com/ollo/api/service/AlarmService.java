package com.ollo.api.service;

import java.time.Instant;
import java.util.List;

import com.ollo.api.dto.AlarmHistoryResponseDto;
import com.ollo.api.dto.PendingAlarmResponseDto;
import com.ollo.api.exception.ResourceNotFoundException;

/**
 * Servicio de alarmas de proceso. Agrupa las operaciones sobre las
 * alarmas que el operador ve y gestiona desde el panel de control.
 */
public interface AlarmService {

       /**
     * Devuelve las alarmas que el operador debe ver en pantalla: las
     * activas y las ya finalizadas pero aún sin reconocer, ordenadas
     * de la más reciente a la más antigua.
     *
     * @return lista de alarmas pendientes (vacía si no hay ninguna).
     */
    List<PendingAlarmResponseDto> findPending();



    /**
     * Marca una alarma como reconocida por un usuario, con el momento actual y un
     * comentario opcional. El reconocimiento es permanente: una alarma ya
     * reconocida no cambia al volver a invocar este método.
     *
     * @param id       identificador de la alarma a reconocer.
     * @param comment  nota opcional del operador (máximo 255 caracteres).
     * @param username usuario que reconoce la alarma.
     * @throws ResourceNotFoundException si la alarma o el usuario no existen.
     */
    void acknowledge(Long id, String comment,String username);
    /**
     * Devuelve el histórico de alarmas registradas en un intervalo de tiempo.
     *
     * @param from instante inicial del intervalo (inclusive).
     * @param to   instante final del intervalo (inclusive).
     * @return lista de alarmas del intervalo, ordenadas de la más reciente a la más antigua.
     */
List<AlarmHistoryResponseDto> findHistory(Instant from, Instant to);

}
