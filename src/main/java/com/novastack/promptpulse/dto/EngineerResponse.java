package com.novastack.promptpulse.dto;

public class EngineerResponse {

    private Long id;
    private String fullName;
    private String team;
    private Long monthlyTokenLimit;
    private boolean active;

    public EngineerResponse() {
    }

    public EngineerResponse(Long id, String fullName, String team,
                            Long monthlyTokenLimit, boolean active) {
        this.id = id;
        this.fullName = fullName;
        this.team = team;
        this.monthlyTokenLimit = monthlyTokenLimit;
        this.active = active;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getMonthlyTokenLimit() {
        return monthlyTokenLimit;
    }

    public void setMonthlyTokenLimit(Long monthlyTokenLimit) {
        this.monthlyTokenLimit = monthlyTokenLimit;
    }

    public String getTeam() {
        return team;
    }

    public void setTeam(String team) {
        this.team = team;
    }
}