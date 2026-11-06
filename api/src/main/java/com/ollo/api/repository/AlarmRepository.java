package com.ollo.api.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ollo.api.model.Alarm;
import com.ollo.api.model.Sensor;

/** Repositorio JPA de {@link Alarm}. */
@Repository
public interface AlarmRepository extends JpaRepository<Alarm,Long> {

    Optional<Alarm> findBySensorAndClearedAtIsNull(Sensor sensor);
}
