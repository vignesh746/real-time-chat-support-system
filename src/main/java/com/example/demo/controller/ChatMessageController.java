package com.example.demo.controller;

import com.example.demo.model.ChatMessage;
import com.example.demo.service.ChatMessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/messages")
public class ChatMessageController {

    @Autowired
    private ChatMessageService service;

    @PostMapping
    public ResponseEntity<ChatMessage> sendMessage(@RequestBody ChatMessage message) {
        return new ResponseEntity<>(service.sendMessage(message), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ChatMessage> getMessage(@PathVariable Long id) {
        return ResponseEntity.ok(service.getMessage(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ChatMessage> updateMessage(@PathVariable Long id, @RequestBody ChatMessage message) {
        return ResponseEntity.ok(service.updateMessage(id, message));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMessage(@PathVariable Long id) {
        service.deleteMessage(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public List<ChatMessage> getAllMessages() {
        return service.getAllMessages();
    }
}
