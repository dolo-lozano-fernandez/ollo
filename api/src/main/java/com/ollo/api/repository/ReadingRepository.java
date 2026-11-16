package com.ollo.api.repository;


import java.time.Instant;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ollo.api.model.Reading;
import com.ollo.api.model.Sensor;


/** Repositorio JPA de {@link Reading}. */
@Repository
public interface ReadingRepository extends JpaRepository<Reading,Long> {


    List<Reading> findBySensorAndMeasuredAtBetweenOrderByMeasuredAtAsc(Sensor sensor, Instant from, Instant to);


}
