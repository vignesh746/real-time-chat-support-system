package com.example.demo.service;

import com.example.demo.model.ChatAnalytics;
import com.example.demo.model.ChatSession;
import com.example.demo.model.User;
import com.example.demo.repository.ChatAnalyticsRepository;
import com.example.demo.repository.ChatSessionRepository;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChatAnalyticsService {

    @Autowired
    private ChatAnalyticsRepository repository;

    @Autowired
    private ChatSessionRepository sessionRepository;

    @Autowired
    private UserRepository userRepository;

    public ChatAnalytics create(ChatAnalytics entity) {
        // Ensure full session
        ChatSession session = sessionRepository.findById(
            entity.getSession().getSessionId()
        ).orElseThrow(() -> new RuntimeException("ChatSession not found"));
        entity.setSession(session);

        // Optionally fetch full agent
        if (entity.getAgent() != null && entity.getAgent().getUserId() != null) {
            User agent = userRepository.findById(entity.getAgent().getUserId())
                .orElseThrow(() -> new RuntimeException("Agent not found"));
            entity.setAgent(agent);
        }

        return repository.save(entity);
    }

    public ChatAnalytics get(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("ChatAnalytics not found"));
    }

    public ChatAnalytics update(Long id, ChatAnalytics updated) {
        ChatAnalytics entity = get(id);

        entity.setResponseTime(updated.getResponseTime());
        entity.setResolutionTime(updated.getResolutionTime());
        entity.setMessageCount(updated.getMessageCount());
        entity.setFirstResponseTime(updated.getFirstResponseTime());
        entity.setTransferCount(updated.getTransferCount());
        entity.setEscalated(updated.isEscalated());

        return repository.save(entity);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

    public List<ChatAnalytics> getAll() {
        return repository.findAll();
    }
}
