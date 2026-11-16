package com.ollo.api.repository;

import com.ollo.api.dto.LatestReadingResponseDto;
import com.ollo.api.model.Reading;
import com.ollo.api.model.Sensor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;


/** Repositorio JPA de {@link Reading}. */
@Repository
public interface ReadingRepository extends JpaRepository<Reading,Long> {


    List<Reading> findBySensorAndMeasuredAtBetweenOrderByMeasuredAtAsc(Sensor sensor, Instant from, Instant to);


}
