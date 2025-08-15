package com.example.demo.repository;

import com.example.demo.model.SessionQueue;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SessionQueueRepository extends JpaRepository<SessionQueue, Long> {
}
