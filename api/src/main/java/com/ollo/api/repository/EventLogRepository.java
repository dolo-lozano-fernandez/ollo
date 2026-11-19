package com.ollo.api.repository;

import com.ollo.api.model.EventLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/** Repositorio JPA de {@link EventLog}. */
@Repository
public interface EventLogRepository extends JpaRepository<EventLog, Long> {
   /**
    * Devuelve todos los eventos del registro de auditoría.
    *
    * @return eventos ordenados del más reciente al más antiguo.
    */
   List<EventLog> findAllByOrderByOccurredAtDesc();

}
