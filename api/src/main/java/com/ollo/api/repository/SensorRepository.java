package com.ollo.api.repository;

import com.ollo.api.model.Device;
import com.ollo.api.model.Sensor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SensorRepository extends JpaRepository<Sensor,Integer> {

    List<Sensor> findByActiveTrueOrderByTagAsc();
    Optional<Sensor> findByDeviceAndTag(Device device,String tag);
}
