package com.hangulflow.hangulflow.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name="lessons")
public class Lesson {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false)
    private String title;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private KoreanLevel targetLevel;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String contentMarkdown;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String roleplayPrompt;

    @Column(nullable = false)
    private boolean completed;

    @Column(nullable = false,updatable = false)
    LocalDateTime createdAt=LocalDateTime.now();

    public Lesson(){}

    public Lesson(User user, String title, KoreanLevel targetLevel, String contentMarkdown, String roleplayPrompt) {
        this.user = user;
        this.title = title;
        this.targetLevel = targetLevel;
        this.contentMarkdown = contentMarkdown;
        this.roleplayPrompt = roleplayPrompt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    public String getRoleplayPrompt() {
        return roleplayPrompt;
    }

    public void setRoleplayPrompt(String roleplayPrompt) {
        this.roleplayPrompt = roleplayPrompt;
    }

    public String getContentMarkdown() {
        return contentMarkdown;
    }

    public void setContentMarkdown(String contentMarkdown) {
        this.contentMarkdown = contentMarkdown;
    }

    public KoreanLevel getTargetLevel() {
        return targetLevel;
    }

    public void setTargetLevel(KoreanLevel targetLevel) {
        this.targetLevel = targetLevel;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
