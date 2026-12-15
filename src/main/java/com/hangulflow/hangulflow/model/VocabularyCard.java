package com.hangulflow.hangulflow.model;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name="vocabulary_cards")
public class VocabularyCard {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="user_id", nullable = false)
    User user;

    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="source_call_id")
    CallSession sourceCall;

    @Column(nullable = false)
    private String hangul;

    //standard hibernate e @column nullable=true=> fara adnotare
    private String romanization;

    @Column(nullable = false)
    private String meaning;

    @Column(length = 500) //default 255
    private String exampleSentence;

    //3 campuri pt algoritmul spaced repetition :

    @Column(nullable = false)
    private int intervalDays=1;

    @Column(nullable = false)
    private double easeFactor=2.5;

    @Column(nullable = false)
    private LocalDate nextReviewDate= LocalDate.now().plusDays(1);


    public VocabularyCard(User user, String hangul, String romanization, String meaning, String exampleSentence) {
        this.user = user;
        this.hangul = hangul;
        this.romanization = romanization;
        this.meaning = meaning;
        this.exampleSentence = exampleSentence;
    }



    public VocabularyCard() {

    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getNextReviewDate() {
        return nextReviewDate;
    }

    public void setNextReviewDate(LocalDate nextReviewDate) {
        this.nextReviewDate = nextReviewDate;
    }

    public double getEaseFactor() {
        return easeFactor;
    }

    public void setEaseFactor(double easeFactor) {
        this.easeFactor = easeFactor;
    }

    public int getIntervalDays() {
        return intervalDays;
    }

    public void setIntervalDays(int intervalDays) {
        this.intervalDays = intervalDays;
    }

    public String getExampleSentence() {
        return exampleSentence;
    }

    public void setExampleSentence(String exampleSentence) {
        this.exampleSentence = exampleSentence;
    }

    public String getRomanization() {
        return romanization;
    }

    public void setRomanization(String romanization) {
        this.romanization = romanization;
    }

    public String getMeaning() {
        return meaning;
    }

    public void setMeaning(String meaning) {
        this.meaning = meaning;
    }

    public String getHangul() {
        return hangul;
    }

    public void setHangul(String hangul) {
        this.hangul = hangul;
    }

    public CallSession getSourceCall() {
        return sourceCall;
    }

    public void setSourceCall(CallSession sourceCall) {
        this.sourceCall = sourceCall;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
