package com.example.demo.controller;

import com.example.demo.model.AgentAvailability;
import com.example.demo.service.AgentAvailabilityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/agent-availability")
public class AgentAvailabilityController {

    @Autowired
    private AgentAvailabilityService service;

    @PostMapping
    public AgentAvailability create(@RequestBody AgentAvailability entity) {
        return service.create(entity);
    }

    @GetMapping("/{id}")
    public AgentAvailability get(@PathVariable Long id) {
        return service.get(id);
    }

    @PutMapping("/{id}")
    public AgentAvailability update(@PathVariable Long id, @RequestBody AgentAvailability updated) {
        return service.update(id, updated);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    @GetMapping
    public List<AgentAvailability> getAll() {
        return service.getAll();
    }
}
