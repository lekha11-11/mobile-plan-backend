package com.example.mobileplan.dto;

public class PlanResponse {

    private Long id;
    private String name;
    private Integer dataLimitGb;
    private Integer voiceMinutes;
    private Integer smsCount;
    private Double price;
    private Integer validityDays;
    private Boolean promotional;

    public PlanResponse() {
    }

    public PlanResponse(Long id,
                        String name,
                        Integer dataLimitGb,
                        Integer voiceMinutes,
                        Integer smsCount,
                        Double price,
                        Integer validityDays,
                        Boolean promotional) {
        this.id = id;
        this.name = name;
        this.dataLimitGb = dataLimitGb;
        this.voiceMinutes = voiceMinutes;
        this.smsCount = smsCount;
        this.price = price;
        this.validityDays = validityDays;
        this.promotional = promotional;
    }

    // --- Getters & Setters ---

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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

    public Boolean getPromotional() {
        return promotional;
    }

    public void setPromotional(Boolean promotional) {
        this.promotional = promotional;
    }
}
