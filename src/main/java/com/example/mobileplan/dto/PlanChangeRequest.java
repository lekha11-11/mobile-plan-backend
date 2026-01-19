package com.example.mobileplan.dto;

public class PlanChangeRequest {

    private Long userId;
    private Long newPlanId;

    public PlanChangeRequest() {
    }

    public PlanChangeRequest(Long userId, Long newPlanId) {
        this.userId = userId;
        this.newPlanId = newPlanId;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getNewPlanId() {
        return newPlanId;
    }

    public void setNewPlanId(Long newPlanId) {
        this.newPlanId = newPlanId;
    }
}
