package com.example.demo.repository;

import com.example.demo.model.AgentAvailability;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AgentAvailabilityRepository extends JpaRepository<AgentAvailability, Long> {
}
