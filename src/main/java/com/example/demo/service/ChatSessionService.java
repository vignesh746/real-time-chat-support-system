package com.example.demo.service;

import com.example.demo.model.ChatSession;
import com.example.demo.model.User;
import com.example.demo.repository.ChatSessionRepository;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChatSessionService {

    @Autowired
    private ChatSessionRepository repository;

    @Autowired
    private UserRepository userRepository;

    public ChatSession createSession(ChatSession session) {
        if (session.getCustomer() != null && session.getCustomer().getUserId() != null) {
            User customer = userRepository.findById(session.getCustomer().getUserId())
                    .orElseThrow(() -> new RuntimeException("Customer not found with ID: " + session.getCustomer().getUserId()));
            session.setCustomer(customer);
        }

        if (session.getAgent() != null && session.getAgent().getUserId() != null) {
            User agent = userRepository.findById(session.getAgent().getUserId())
                    .orElseThrow(() -> new RuntimeException("Agent not found with ID: " + session.getAgent().getUserId()));
            session.setAgent(agent);
        }

        return repository.save(session);
    }

    public ChatSession getSession(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Session not found with ID: " + id));
    }

    public ChatSession updateSession(Long id, ChatSession updated) {
        ChatSession session = getSession(id);

        if (updated.getAgent() != null && updated.getAgent().getUserId() != null) {
            User agent = userRepository.findById(updated.getAgent().getUserId())
                    .orElseThrow(() -> new RuntimeException("Agent not found with ID: " + updated.getAgent().getUserId()));
            session.setAgent(agent);
        }

        session.setEndTime(updated.getEndTime());
        session.setStatus(updated.getStatus());
        session.setSatisfactionRating(updated.getSatisfactionRating());
        session.setFeedbackComments(updated.getFeedbackComments());
        session.setPriority(updated.getPriority());
        session.setTags(updated.getTags());
        session.setLastUpdated(updated.getLastUpdated());

        return repository.save(session);
    }

    public void deleteSession(Long id) {
        repository.deleteById(id);
    }

    public List<ChatSession> getAllSessions() {
        return repository.findAll();
    }
}
