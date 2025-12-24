package com.redditinsights.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * A monitoring sonar
 */
public class Sonar {
    private String id;
    private String name;
    private String query;
    private String description;
    private boolean enabled;
    private String schedule;
    @JsonProperty("lastExecutedAt")
    private String lastExecutedAt;
    @JsonProperty("nextExecutionAt")
    private String nextExecutionAt;
    @JsonProperty("createdAt")
    private String createdAt;

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getQuery() { return query; }
    public void setQuery(String query) { this.query = query; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public boolean isEnabled() { return enabled; }
    public void setEnabled(boolean enabled) { this.enabled = enabled; }

    public String getSchedule() { return schedule; }
    public void setSchedule(String schedule) { this.schedule = schedule; }

    public String getLastExecutedAt() { return lastExecutedAt; }
    public void setLastExecutedAt(String lastExecutedAt) { this.lastExecutedAt = lastExecutedAt; }

    public String getNextExecutionAt() { return nextExecutionAt; }
    public void setNextExecutionAt(String nextExecutionAt) { this.nextExecutionAt = nextExecutionAt; }

    public String getCreatedAt() { return createdAt; }
    public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }
}

