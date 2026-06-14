package com.disasterrelief.backend.service;

import com.disasterrelief.backend.entity.Incident;
import com.disasterrelief.backend.repository.IncidentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class IncidentService {

    private final IncidentRepository repository;

    public Incident createIncident(Incident incident) {
        return repository.save(incident);
    }

    public List<Incident> getAllIncidents() {
        return repository.findAll();
    }

    public Incident getIncident(Long id) {
        return repository.findById(id)
                .orElseThrow();
    }

    public void deleteIncident(Long id) {
        repository.deleteById(id);
    }
}