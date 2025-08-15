package com.example.demo.service;

import com.example.demo.model.ChatMessage;
import com.example.demo.model.ChatSession;
import com.example.demo.model.User;
import com.example.demo.repository.ChatMessageRepository;
import com.example.demo.repository.ChatSessionRepository;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.util.List;

@Service
public class ChatMessageService {

    @Autowired
    private ChatMessageRepository repository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ChatSessionRepository sessionRepository;

    public ChatMessage sendMessage(ChatMessage message) {
        // Fetch full session
        ChatSession session = sessionRepository.findById(
            message.getSession().getSessionId()
        ).orElseThrow(() -> new RuntimeException("ChatSession not found"));
        message.setSession(session);

        // Fetch sender
        User sender = userRepository.findById(
            message.getSender().getUserId()
        ).orElseThrow(() -> new RuntimeException("Sender not found"));
        message.setSender(sender);

        // Fetch receiver
        User receiver = userRepository.findById(
            message.getReceiver().getUserId()
        ).orElseThrow(() -> new RuntimeException("Receiver not found"));
        message.setReceiver(receiver);

        return repository.save(message);
    }

    public ChatMessage getMessage(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Message not found"));
    }

    public ChatMessage updateMessage(Long id, ChatMessage updated) {
        ChatMessage message = getMessage(id);

        message.setContent(updated.getContent());
        message.setEdited(true);
        message.setEditedTimestamp(new Timestamp(System.currentTimeMillis()));

        return repository.save(message);
    }

    public void deleteMessage(Long id) {
        repository.deleteById(id);
    }

    public List<ChatMessage> getAllMessages() {
        return repository.findAll();
    }
}
