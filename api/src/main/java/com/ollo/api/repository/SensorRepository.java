package com.ollo.api.repository;

import com.ollo.api.model.Device;
import com.ollo.api.model.Sensor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
@Repository
public interface SensorRepository extends JpaRepository<Sensor,Integer> {
    Optional<Sensor> findByDeviceAndTag(Device device, String tag);
}
