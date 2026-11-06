package com.ollo.api.repository;

import com.ollo.api.model.Device;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/** Repositorio JPA de {@link Device}. */
public interface DeviceRepository extends JpaRepository<Device,Integer> {
    Optional<Device> findByCode(String code);
}
