package com.example.task.repository;

import com.example.task.entity.Incident;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface IncidentRepository extends
        JpaRepository<Incident, Long>,
        JpaSpecificationExecutor<Incident> {
}

