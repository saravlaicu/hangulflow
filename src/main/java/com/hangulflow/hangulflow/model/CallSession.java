package com.hangulflow.hangulflow.model;


import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name="call_sessions")
public class CallSession {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name= "user_id", nullable = false)
    User user;

    @Column(nullable=false)
    private String scenarioType;

    @Column(nullable = false)
    private LocalDateTime startedAt;

    private LocalDateTime endedAt;

    //  conv salvata ca JSON
    @Column(columnDefinition = "TEXT")
    private String transcriptJson="[]";


    // Raportul post-apel (corecții, nivel estimat, cuvinte noi) salvat ca JSON
    @Column(columnDefinition = "TEXT")
    private String feedbackReportJson="[]";


    public CallSession(User user, String scenarioType) {
        this.user = user;
        this.scenarioType = scenarioType;
    }

    public CallSession(){}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFeedbackReportJson() {
        return feedbackReportJson;
    }

    public void setFeedbackReportJson(String feedbackReportJson) {
        this.feedbackReportJson = feedbackReportJson;
    }

    public String getTranscriptJson() {
        return transcriptJson;
    }

    public void setTranscriptJson(String transcriptJson) {
        this.transcriptJson = transcriptJson;
    }

    public LocalDateTime getEndedAt() {
        return endedAt;
    }

    public void setEndedAt(LocalDateTime endedAt) {
        this.endedAt = endedAt;
    }

    public LocalDateTime getStaredAt() {
        return startedAt;
    }

    public void setStaredAt(LocalDateTime staredAt) {
        this.startedAt = staredAt;
    }

    public String getScenarioType() {
        return scenarioType;
    }

    public void setScenarioType(String scenarioType) {
        this.scenarioType = scenarioType;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
