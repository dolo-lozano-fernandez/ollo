package com.ollo.api.repository;

import com.ollo.api.model.EventLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/** Repositorio JPA de {@link EventLog}. */
@Repository
public interface EventLogRepository extends JpaRepository<EventLog, Long> {
}
