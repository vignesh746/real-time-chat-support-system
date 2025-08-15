package com.example.demo.controller;

import com.example.demo.model.ChatAnalytics;
import com.example.demo.service.ChatAnalyticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/chat-analytics")
public class ChatAnalyticsController {

    @Autowired
    private ChatAnalyticsService service;

    @PostMapping
    public ChatAnalytics create(@RequestBody ChatAnalytics entity) {
        return service.create(entity);
    }

    @GetMapping("/{id}")
    public ChatAnalytics get(@PathVariable Long id) {
        return service.get(id);
    }

    @PutMapping("/{id}")
    public ChatAnalytics update(@PathVariable Long id, @RequestBody ChatAnalytics updated) {
        return service.update(id, updated);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    @GetMapping
    public List<ChatAnalytics> getAll() {
        return service.getAll();
    }
}
