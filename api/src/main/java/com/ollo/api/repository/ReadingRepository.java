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

    /**
     * Busca las lecturas de un sensor en un intervalo de tiempo.
     *
     * @param sensor sensor del que se buscan las lecturas.
     * @param from   instante inicial del intervalo (inclusive).
     * @param to     instante final del intervalo (inclusive).
     * @return lecturas del sensor en el intervalo, ordenadas de la más antigua a la más reciente.
     */
    List<Reading> findBySensorAndMeasuredAtBetweenOrderByMeasuredAtAsc(Sensor sensor, Instant from, Instant to);


}
