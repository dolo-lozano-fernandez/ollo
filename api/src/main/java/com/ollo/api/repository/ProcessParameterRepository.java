package com.ollo.api.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ollo.api.model.Device;
import com.ollo.api.model.ProcessParameter;


/** Repositorio JPA de {@link ProcessParameter}. */
@Repository 
public interface ProcessParameterRepository extends  JpaRepository<ProcessParameter, Integer>{
        /**
     * Busca un parámetro de proceso por el dispositivo y el nombre.
     *
     * @param device    dispositivo al que pertenece el parámetro.
     * @param paramKey  nombre del parámetro (p. ej. {@code holding_tube_volume}).
     * @return el parámetro o vacío si no existe.
     */    
    Optional<ProcessParameter> findByDeviceAndParamKey(Device device, String paramKey);
}
