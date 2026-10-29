package com.ollo.api.repository;

import com.ollo.api.model.LatestReading;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LatestReadingRepository extends JpaRepository<LatestReading,Long> {
 List<LatestReading> findAllByOrderByTagAsc();
}
