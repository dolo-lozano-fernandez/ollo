package com.ollo.api.repository;

import com.ollo.api.model.Reading;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReadingRepository extends JpaRepository<Reading,Long> {
}
