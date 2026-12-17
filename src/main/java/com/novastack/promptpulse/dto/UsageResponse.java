package com.novastack.promptpulse.dto;

import java.time.LocalDateTime;

public class UsageResponse {

    private Long id;
    private String engineerName;
    private String modelName;
    private Integer inputTokens;
    private Integer outputTokens;
    private String purpose;
    private LocalDateTime usedAt;

    public UsageResponse() {
    }

    public UsageResponse(Long id, String engineerName, String modelName,
                         Integer inputTokens, Integer outputTokens,
                         String purpose, LocalDateTime usedAt) {
        this.id = id;
        this.engineerName = engineerName;
        this.modelName = modelName;
        this.inputTokens = inputTokens;
        this.outputTokens = outputTokens;
        this.purpose = purpose;
        this.usedAt = usedAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEngineerName() {
        return engineerName;
    }

    public void setEngineerName(String engineerName) {
        this.engineerName = engineerName;
    }

    public String getModelName() {
        return modelName;
    }

    public void setModelName(String modelName) {
        this.modelName = modelName;
    }

    public Integer getInputTokens() {
        return inputTokens;
    }

    public void setInputTokens(Integer inputTokens) {
        this.inputTokens = inputTokens;
    }

    public Integer getOutputTokens() {
        return outputTokens;
    }

    public void setOutputTokens(Integer outputTokens) {
        this.outputTokens = outputTokens;
    }

    public String getPurpose() {
        return purpose;
    }

    public void setPurpose(String purpose) {
        this.purpose = purpose;
    }

    public LocalDateTime getUsedAt() {
        return usedAt;
    }

    public void setUsedAt(LocalDateTime usedAt) {
        this.usedAt = usedAt;
    }
}