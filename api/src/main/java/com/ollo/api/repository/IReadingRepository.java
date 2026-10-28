package com.ollo.api.repository;

import com.ollo.api.model.Reading;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IReadingRepository extends JpaRepository<Reading,Long> {
}
