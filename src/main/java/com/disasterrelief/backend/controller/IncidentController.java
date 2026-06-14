package com.disasterrelief.backend.controller;

import com.disasterrelief.backend.entity.Incident;
import com.disasterrelief.backend.service.IncidentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/incidents")
@RequiredArgsConstructor
@CrossOrigin("*")
public class IncidentController {

    private final IncidentService service;

    @PostMapping
    public Incident create(@RequestBody Incident incident) {
        return service.createIncident(incident);
    }

    @GetMapping
    public List<Incident> getAll() {
        return service.getAllIncidents();
    }

    @GetMapping("/{id}")
    public Incident getOne(@PathVariable Long id) {
        return service.getIncident(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.deleteIncident(id);
    }
}