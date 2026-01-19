package com.example.mobileplan.dto;

public class CurrentSubscriptionResponse {

    private Long subscriptionId;
    private Long planId;
    private String planName;
    private Integer dataLimitGb;
    private Integer voiceMinutes;
    private Integer smsCount;
    private Double price;
    private Integer validityDays;
    private String status;

    public CurrentSubscriptionResponse() {
    }

    public CurrentSubscriptionResponse(Long subscriptionId,
                                       Long planId,
                                       String planName,
                                       Integer dataLimitGb,
                                       Integer voiceMinutes,
                                       Integer smsCount,
                                       Double price,
                                       Integer validityDays,
                                       String status) {
        this.subscriptionId = subscriptionId;
        this.planId = planId;
        this.planName = planName;
        this.dataLimitGb = dataLimitGb;
        this.voiceMinutes = voiceMinutes;
        this.smsCount = smsCount;
        this.price = price;
        this.validityDays = validityDays;
        this.status = status;
    }

    public Long getSubscriptionId() {
        return subscriptionId;
    }

    public void setSubscriptionId(Long subscriptionId) {
        this.subscriptionId = subscriptionId;
    }

    public Long getPlanId() {
        return planId;
    }

    public void setPlanId(Long planId) {
        this.planId = planId;
    }

    public String getPlanName() {
        return planName;
    }

    public void setPlanName(String planName) {
        this.planName = planName;
    }

    public Integer getDataLimitGb() {
        return dataLimitGb;
    }

    public void setDataLimitGb(Integer dataLimitGb) {
        this.dataLimitGb = dataLimitGb;
    }

    public Integer getVoiceMinutes() {
        return voiceMinutes;
    }

    public void setVoiceMinutes(Integer voiceMinutes) {
        this.voiceMinutes = voiceMinutes;
    }

    public Integer getSmsCount() {
        return smsCount;
    }

    public void setSmsCount(Integer smsCount) {
        this.smsCount = smsCount;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Integer getValidityDays() {
        return validityDays;
    }

    public void setValidityDays(Integer validityDays) {
        this.validityDays = validityDays;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
