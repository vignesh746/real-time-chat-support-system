package com.example.demo.service;

import com.example.demo.model.AgentAvailability;
import com.example.demo.model.User;
import com.example.demo.repository.AgentAvailabilityRepository;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AgentAvailabilityService {

    @Autowired
    private AgentAvailabilityRepository repository;

    @Autowired
    private UserRepository userRepository;

    public AgentAvailability create(AgentAvailability entity) {
        Long agentId = entity.getAgent().getUserId();
        User agent = userRepository.findById(agentId)
                .orElseThrow(() -> new RuntimeException("Agent not found with ID: " + agentId));

        entity.setAgent(agent);
        return repository.save(entity);
    }

    public AgentAvailability get(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("AgentAvailability not found with ID: " + id));
    }

    public AgentAvailability update(Long id, AgentAvailability updated) {
        AgentAvailability entity = get(id);

        if (updated.getAgent() != null && updated.getAgent().getUserId() != null) {
            User agent = userRepository.findById(updated.getAgent().getUserId())
                    .orElseThrow(() -> new RuntimeException("Agent not found with ID: " + updated.getAgent().getUserId()));
            entity.setAgent(agent);
        }

        entity.setStatus(updated.getStatus());
        entity.setCurrentChatCount(updated.getCurrentChatCount());
        entity.setLastStatusUpdate(updated.getLastStatusUpdate());
        entity.setMaxConcurrentChats(updated.getMaxConcurrentChats());
        entity.setShiftStart(updated.getShiftStart());
        entity.setShiftEnd(updated.getShiftEnd());
        entity.setSkills(updated.getSkills());
        entity.setLanguages(updated.getLanguages());

        return repository.save(entity);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

    public List<AgentAvailability> getAll() {
        return repository.findAll();
    }
}
