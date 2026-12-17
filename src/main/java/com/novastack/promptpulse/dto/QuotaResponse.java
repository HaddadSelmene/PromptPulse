package com.novastack.promptpulse.dto;

public class QuotaResponse {

    private Long consumedTokens;
    private Long remainingQuota;
    private double usagePercentage;
    private String status;

    public QuotaResponse() {
    }

    public QuotaResponse(Long consumedTokens, Long remainingQuota,
                         double usagePercentage, String status) {
        this.consumedTokens = consumedTokens;
        this.remainingQuota = remainingQuota;
        this.usagePercentage = usagePercentage;
        this.status = status;
    }

    public Long getConsumedTokens() {
        return consumedTokens;
    }

    public void setConsumedTokens(Long consumedTokens) {
        this.consumedTokens = consumedTokens;
    }

    public Long getRemainingQuota() {
        return remainingQuota;
    }

    public void setRemainingQuota(Long remainingQuota) {
        this.remainingQuota = remainingQuota;
    }

    public double getUsagePercentage() {
        return usagePercentage;
    }

    public void setUsagePercentage(double usagePercentage) {
        this.usagePercentage = usagePercentage;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}