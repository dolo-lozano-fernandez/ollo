package com.ollo.api.repository;

import com.ollo.api.model.ProcessParameter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IProcessParameterRepository extends JpaRepository<ProcessParameter, Integer> {
}
