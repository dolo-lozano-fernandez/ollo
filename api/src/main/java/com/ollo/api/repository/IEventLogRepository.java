package com.ollo.api.repository;

import com.ollo.api.model.EventLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IEventLogRepository extends JpaRepository<EventLog, Long> {
}
