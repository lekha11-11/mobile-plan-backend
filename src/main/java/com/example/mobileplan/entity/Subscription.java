package com.example.mobileplan.entity;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "subscriptions")
public class Subscription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // One user can have many subscriptions (for multiple numbers later)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "plan_id")
    private Plan currentPlan;

    private LocalDate startDate;
    private LocalDate endDate;

    // ACTIVE, EXPIRED, CANCELLED
    private String status;

    // --- Constructors ---

    public Subscription() {
    }

    public Subscription(Long id,
                        User user,
                        Plan currentPlan,
                        LocalDate startDate,
                        LocalDate endDate,
                        String status) {
        this.id = id;
        this.user = user;
        this.currentPlan = currentPlan;
        this.startDate = startDate;
        this.endDate = endDate;
        this.status = status;
    }

    // --- Getters & Setters ---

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

    public Plan getCurrentPlan() {
        return currentPlan;
    }

    public void setCurrentPlan(Plan currentPlan) {
        this.currentPlan = currentPlan;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
