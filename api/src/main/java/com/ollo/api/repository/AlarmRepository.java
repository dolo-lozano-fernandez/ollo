package com.ollo.api.repository;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ollo.api.model.Alarm;
import com.ollo.api.model.Sensor;

/** Repositorio JPA de {@link Alarm}. */
@Repository
public interface AlarmRepository extends JpaRepository<Alarm,Long> {

        /**
     * Busca la alarma abierta de un sensor, si existe. Una alarma está
     * abierta mientras no se ha cerrado (su {@code cleared_at} es {@code NULL}).
     *
     * @param sensor sensor sobre el que buscar.
     * @return la alarma abierta o vacío si el sensor no tiene ninguna.
     */
    Optional<Alarm> findBySensorAndClearedAtIsNull(Sensor sensor);

    /**
     * Busca las alarmas disparadas en un intervalo de tiempo.
     *
     * @param from instante inicial del intervalo (inclusive).
     * @param to   instante final del intervalo (inclusive).
     * @return alarmas con {@code raisedAt} entre {@code from} y {@code to}, ordenadas de la más reciente a la más antigua.
     */
    List<Alarm> findByRaisedAtBetweenOrderByRaisedAtDesc(Instant from, Instant to);
}
