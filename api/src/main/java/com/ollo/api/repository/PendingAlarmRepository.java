package com.ollo.api.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ollo.api.model.PendingAlarm;


/** Repositorio JPA de {@link PendingAlarm} sobre la vista {@code v_pending_alarm}. */
@Repository 
public interface  PendingAlarmRepository extends JpaRepository<PendingAlarm, Long> {
        /**
     * Devuelve las alarmas que el operador debe ver, ordenadas de la más
     * reciente a la más antigua.
     *
     * @return lista de alarmas pendientes.
     */
    List<PendingAlarm> findAllByOrderByRaisedAtDesc();
}
