package com.ollo.api.repository;

import com.ollo.api.model.LatestReading;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


/** Repositorio JPA de {@link LatestReading} sobre la vista {@code v_latest_reading}. */
@Repository
public interface LatestReadingRepository extends JpaRepository<LatestReading,Long> {

        /**
     * Devuelve el último valor de cada sensor activo, ordenados por tag.
     *
     * @return lista de últimas lecturas.
     */
 List<LatestReading> findAllByOrderByTagAsc();


}
