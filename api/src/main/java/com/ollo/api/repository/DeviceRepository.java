package com.ollo.api.repository;

import com.ollo.api.model.Device;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/** Repositorio JPA de {@link Device}. */
public interface DeviceRepository extends JpaRepository<Device,Integer> {

        /**
     * Busca un dispositivo por su código único (el que viene en el
     * mensaje MQTT).
     *
     * @param code código del dispositivo.
     * @return el dispositivo o vacío si no existe.
     */
    Optional<Device> findByCode(String code);
}
