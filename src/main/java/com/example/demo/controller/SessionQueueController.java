package com.example.demo.controller;

import com.example.demo.model.SessionQueue;
import com.example.demo.service.SessionQueueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/session-queue")
public class SessionQueueController {

    @Autowired
    private SessionQueueService service;

    @PostMapping
    public SessionQueue create(@RequestBody SessionQueue entity) {
        return service.create(entity);
    }

    @GetMapping("/{id}")
    public SessionQueue get(@PathVariable Long id) {
        return service.get(id);
    }

    @PutMapping("/{id}")
    public SessionQueue update(@PathVariable Long id, @RequestBody SessionQueue updated) {
        return service.update(id, updated);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    @GetMapping
    public List<SessionQueue> getAll() {
        return service.getAll();
    }
}
