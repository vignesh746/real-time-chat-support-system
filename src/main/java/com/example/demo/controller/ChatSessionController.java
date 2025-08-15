package com.example.demo.controller;

import com.example.demo.model.ChatSession;
import com.example.demo.service.ChatSessionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sessions")
public class ChatSessionController {

    @Autowired
    private ChatSessionService service;

    @PostMapping
    public ResponseEntity<ChatSession> createSession(@RequestBody ChatSession session) {
        return new ResponseEntity<>(service.createSession(session), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ChatSession> getSession(@PathVariable Long id) {
        return ResponseEntity.ok(service.getSession(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ChatSession> updateSession(@PathVariable Long id, @RequestBody ChatSession session) {
        return ResponseEntity.ok(service.updateSession(id, session));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSession(@PathVariable Long id) {
        service.deleteSession(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public List<ChatSession> getAllSessions() {
        return service.getAllSessions();
    }
}
