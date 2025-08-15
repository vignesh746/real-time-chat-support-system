package com.example.demo.repository;

import com.example.demo.model.ChatAnalytics;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChatAnalyticsRepository extends JpaRepository<ChatAnalytics, Long> {
    
}
