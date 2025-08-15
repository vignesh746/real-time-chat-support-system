package com.example.demo.model;

import jakarta.persistence.*;
import java.sql.Timestamp;

@Entity
@Table(name = "chat_analytics")
public class ChatAnalytics {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long analyticsId;

    @OneToOne
    @JoinColumn(name = "session_id", nullable = false)
    private ChatSession session;

    @ManyToOne
    @JoinColumn(name = "agent_id")
    private User agent;

    private int responseTime = 0;
    private int resolutionTime = 0;
    private int messageCount = 0;
    private int firstResponseTime = 0;
    private int transferCount = 0;
    private boolean escalated = false;

    private Timestamp createdDate = new Timestamp(System.currentTimeMillis());

    // Getters and Setters
    public Long getAnalyticsId() {
        return analyticsId;
    }

    public void setAnalyticsId(Long analyticsId) {
        this.analyticsId = analyticsId;
    }

    public ChatSession getSession() {
        return session;
    }

    public void setSession(ChatSession session) {
        this.session = session;
    }

    public User getAgent() {
        return agent;
    }

    public void setAgent(User agent) {
        this.agent = agent;
    }

    public int getResponseTime() {
        return responseTime;
    }

    public void setResponseTime(int responseTime) {
        this.responseTime = responseTime;
    }

    public int getResolutionTime() {
        return resolutionTime;
    }

    public void setResolutionTime(int resolutionTime) {
        this.resolutionTime = resolutionTime;
    }

    public int getMessageCount() {
        return messageCount;
    }

    public void setMessageCount(int messageCount) {
        this.messageCount = messageCount;
    }

    public int getFirstResponseTime() {
        return firstResponseTime;
    }

    public void setFirstResponseTime(int firstResponseTime) {
        this.firstResponseTime = firstResponseTime;
    }

    public int getTransferCount() {
        return transferCount;
    }

    public void setTransferCount(int transferCount) {
        this.transferCount = transferCount;
    }

    public boolean isEscalated() {
        return escalated;
    }

    public void setEscalated(boolean escalated) {
        this.escalated = escalated;
    }

    public Timestamp getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(Timestamp createdDate) {
        this.createdDate = createdDate;
    }
}
