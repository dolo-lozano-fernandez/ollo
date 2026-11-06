package com.ollo.api.repository;

import com.ollo.api.model.Reading;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


/** Repositorio JPA de {@link Reading}. */
@Repository
public interface ReadingRepository extends JpaRepository<Reading,Long> {
}
