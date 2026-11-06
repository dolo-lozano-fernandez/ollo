package com.ollo.api.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ollo.api.model.Device;
import com.ollo.api.model.Sensor;

/** Repositorio JPA de {@link Sensor}. */
@Repository
public interface SensorRepository extends JpaRepository<Sensor,Integer> {
    Optional<Sensor> findByDeviceAndTag(Device device, String tag);
}
