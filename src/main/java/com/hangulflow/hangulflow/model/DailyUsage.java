package com.hangulflow.hangulflow.model;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name="daily_usages",
        uniqueConstraints = {@UniqueConstraint(columnNames = {"user_id","usage_date"})})
public class DailyUsage {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable=false)
    private User user;

    @Column(name="usage_date", nullable=false)
    private LocalDate usageDate;

    @Column(nullable=false) // max 1800 sec
    int secondUsed=0;

    public DailyUsage(User user, LocalDate usageDate) {
        this.user = user;
        this.usageDate=usageDate;
    }

    public DailyUsage(){};

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public int getSecondUsed() {
        return secondUsed;
    }

    public void setSecondUsed(int secondUsed) {
        this.secondUsed = secondUsed;
    }

    public LocalDate getUsageDate() {
        return usageDate;
    }

    public void setUsageDate(LocalDate usageDate) {
        this.usageDate = usageDate;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
