package com.example.mobileplan.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // PLAN_CHANGE, NEW_ACTIVATION, RENEWAL
    private String type;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "old_plan_id")
    private Plan oldPlan;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "new_plan_id")
    private Plan newPlan;

    private Double amount;

    // PENDING, COMPLETED, FAILED
    private String status;

    private LocalDateTime createdAt;
    private LocalDateTime completedAt;

    // --- Constructors ---

    public Order() {
    }

    public Order(Long id,
                 String type,
                 User user,
                 Plan oldPlan,
                 Plan newPlan,
                 Double amount,
                 String status,
                 LocalDateTime createdAt,
                 LocalDateTime completedAt) {
        this.id = id;
        this.type = type;
        this.user = user;
        this.oldPlan = oldPlan;
        this.newPlan = newPlan;
        this.amount = amount;
        this.status = status;
        this.createdAt = createdAt;
        this.completedAt = completedAt;
    }

    // --- Getters & Setters ---

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Plan getOldPlan() {
        return oldPlan;
    }

    public void setOldPlan(Plan oldPlan) {
        this.oldPlan = oldPlan;
    }

    public Plan getNewPlan() {
        return newPlan;
    }

    public void setNewPlan(Plan newPlan) {
        this.newPlan = newPlan;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getCompletedAt() {
        return completedAt;
    }

    public void setCompletedAt(LocalDateTime completedAt) {
        this.completedAt = completedAt;
    }
}
