package com.ollo.api.repository;

import java.util.Optional;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ollo.api.model.Device;
import com.ollo.api.model.Sensor;

/** Repositorio JPA de {@link Sensor}. */
@Repository
public interface SensorRepository extends JpaRepository<Sensor,Integer> {
        /**
     * Busca un sensor por el dispositivo y el tag P&ID.
     *
     * @param device dispositivo al que pertenece el sensor.
     * @param tag    tag del P&ID (p. ej. {@code TT-101}).
     * @return el sensor o vacío si no existe.
     */
    Optional<Sensor> findByDeviceAndTag(Device device, String tag);

        /**
     * Devuelve los sensores activos ordenados por tag, para el catálogo
     * del panel de inicio.
     *
     * @return lista de sensores activos.
     */
    List<Sensor> findByActiveTrueOrderByTagAsc();

    Optional<Sensor> findByTag(String tag);
}
