package com.example.mobileplan.dto;

import java.time.LocalDateTime;

public class OrderResponse {

    private Long orderId;
    private String type;
    private String status;
    private Double amount;
    private Long oldPlanId;
    private Long newPlanId;
    private LocalDateTime createdAt;
    private LocalDateTime completedAt;

    public OrderResponse() {
    }

    public OrderResponse(Long orderId,
                         String type,
                         String status,
                         Double amount,
                         Long oldPlanId,
                         Long newPlanId,
                         LocalDateTime createdAt,
                         LocalDateTime completedAt) {
        this.orderId = orderId;
        this.type = type;
        this.status = status;
        this.amount = amount;
        this.oldPlanId = oldPlanId;
        this.newPlanId = newPlanId;
        this.createdAt = createdAt;
        this.completedAt = completedAt;
    }

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public Long getOldPlanId() {
        return oldPlanId;
    }

    public void setOldPlanId(Long oldPlanId) {
        this.oldPlanId = oldPlanId;
    }

    public Long getNewPlanId() {
        return newPlanId;
    }

    public void setNewPlanId(Long newPlanId) {
        this.newPlanId = newPlanId;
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
