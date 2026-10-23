package com.ollo.api.repository;

import com.ollo.api.model.Sensor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SensorRepository extends JpaRepository<Sensor,Integer> {

    List<Sensor> findByActiveTrueOrderByTagAsc();
}
