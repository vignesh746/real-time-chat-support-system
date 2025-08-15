package com.example.demo.service;

import com.example.demo.model.ChatSession;
import com.example.demo.model.SessionQueue;
import com.example.demo.repository.ChatSessionRepository;
import com.example.demo.repository.SessionQueueRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SessionQueueService {

    @Autowired
    private SessionQueueRepository queueRepository;

    @Autowired
    private ChatSessionRepository sessionRepository;

    public SessionQueue create(SessionQueue entity) {
        // Attach full ChatSession object
        ChatSession session = sessionRepository.findById(entity.getSession().getSessionId())
                .orElseThrow(() -> new RuntimeException("ChatSession not found"));

        entity.setSession(session);

        return queueRepository.save(entity);
    }

    public SessionQueue get(Long id) {
        return queueRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("SessionQueue not found"));
    }

    public SessionQueue update(Long id, SessionQueue updated) {
        SessionQueue entity = get(id);

        if (updated.getSession() != null && updated.getSession().getSessionId() != null) {
            ChatSession session = sessionRepository.findById(updated.getSession().getSessionId())
                    .orElseThrow(() -> new RuntimeException("ChatSession not found"));
            entity.setSession(session);
        }

        entity.setQueuedAt(updated.getQueuedAt());
        entity.setPosition(updated.getPosition());
        entity.setNotes(updated.getNotes());

        return queueRepository.save(entity);
    }

    public void delete(Long id) {
        queueRepository.deleteById(id);
    }

    public List<SessionQueue> getAll() {
        return queueRepository.findAll();
    }
}
