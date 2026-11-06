package com.ollo.api.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ollo.api.model.Alarm;
import com.ollo.api.model.Sensor;

@Repository
public interface AlarmRepository extends JpaRepository<Alarm,Long> {

    Optional<Alarm> findBySensorAndClearedAtIsNull(Sensor sensor);
}
