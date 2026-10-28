package com.ollo.api.repository;

import com.ollo.api.model.Alarm;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IAlarmRepository extends JpaRepository<Alarm,Long> {
}
