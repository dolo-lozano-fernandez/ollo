package com.ollo.api.repository;

import com.ollo.api.model.EventLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/** Repositorio JPA de {@link EventLog}. */
@Repository
public interface EventLogRepository extends JpaRepository<EventLog, Long> {

   List<EventLog> findAllByOrderByOccurredAtDesc();

}
