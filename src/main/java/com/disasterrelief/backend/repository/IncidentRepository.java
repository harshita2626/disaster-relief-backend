package com.disasterrelief.backend.repository;

import com.disasterrelief.backend.entity.Incident;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IncidentRepository
        extends JpaRepository<Incident, Long> {

}