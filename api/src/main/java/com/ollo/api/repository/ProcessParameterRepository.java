package com.ollo.api.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ollo.api.model.Device;
import com.ollo.api.model.ProcessParameter;


/** Repositorio JPA de {@link ProcessParameter}. */
@Repository 
public interface ProcessParameterRepository extends  JpaRepository<ProcessParameter, Integer>{
    Optional<ProcessParameter> findByDeviceAndParamKey(Device device, String paramKey);
}
