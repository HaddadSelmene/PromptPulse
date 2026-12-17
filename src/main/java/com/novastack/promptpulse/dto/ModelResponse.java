package com.novastack.promptpulse.dto;

public class ModelResponse {

    private Long id;
    private String provider;
    private String modelName;
    private boolean active;

    public ModelResponse() {
    }

    public ModelResponse(Long id, String provider, String modelName, boolean active) {
        this.id = id;
        this.provider = provider;
        this.modelName = modelName;
        this.active = active;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getProvider() {
        return provider;
    }

    public void setProvider(String provider) {
        this.provider = provider;
    }

    public String getModelName() {
        return modelName;
    }

    public void setModelName(String modelName) {
        this.modelName = modelName;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}
