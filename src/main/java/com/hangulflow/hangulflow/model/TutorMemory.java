package com.hangulflow.hangulflow.model;


import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name="tutor_memories")
public class TutorMemory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    User user;

//AI ul retine date personale discutate pentru a avea conversatii confortabile
    @Column(columnDefinition = "TEXT")
    private String personalFactsSummary="";

    //Ai ul retine contextul utimei conversatii pentru a putea continua conv urmat zi
    @Column(columnDefinition = "TEXT")
    private String lastTopicContext="";

    //lista json cu greselile sesizate de ai in vorbirea userului
    @Column(columnDefinition = "TEXT")
    private String activeWeakPointsJson= "[]";

    //cand a fost memoria actualizata ultima data
    @Column(nullable = false)
    private LocalDateTime updatedAt= LocalDateTime.now();

    public TutorMemory(User user) {
        this.user = user;
    }

    public TutorMemory(){}

    @PreUpdate
    public void onUpdate(){
        this.updatedAt=LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public String getPersonalFactsSummary() {
        return personalFactsSummary;
    }

    public void setPersonalFactsSummary(String personalFactsSummary) {
        this.personalFactsSummary = personalFactsSummary;
    }

    public String getLastTopicContext() {
        return lastTopicContext;
    }

    public void setLastTopicContext(String lastTopicContext) {
        this.lastTopicContext = lastTopicContext;
    }

    public String getActiveWeakPointsJson() {
        return activeWeakPointsJson;
    }

    public void setActiveWeakPointsJson(String activeWeakPointsJson) {
        this.activeWeakPointsJson = activeWeakPointsJson;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
