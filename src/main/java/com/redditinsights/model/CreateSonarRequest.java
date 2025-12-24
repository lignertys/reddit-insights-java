package com.redditinsights.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;

/**
 * Request for creating a sonar
 */
public class CreateSonarRequest {
    private String name;
    private String query;
    private String description;
    private String schedule;
    private Map<String, Object> triggers;
    @JsonProperty("notifyEmail")
    private Boolean notifyEmail;
    @JsonProperty("notifySlack")
    private Boolean notifySlack;
    @JsonProperty("slackWebhook")
    private String slackWebhook;

    public CreateSonarRequest() {}

    public CreateSonarRequest(String name, String query) {
        this.name = name;
        this.query = query;
        this.schedule = "daily";
        this.notifyEmail = true;
        this.notifySlack = false;
    }

    public String getName() { return name; }
    public CreateSonarRequest setName(String name) { this.name = name; return this; }

    public String getQuery() { return query; }
    public CreateSonarRequest setQuery(String query) { this.query = query; return this; }

    public String getDescription() { return description; }
    public CreateSonarRequest setDescription(String description) { this.description = description; return this; }

    public String getSchedule() { return schedule; }
    public CreateSonarRequest setSchedule(String schedule) { this.schedule = schedule; return this; }

    public Map<String, Object> getTriggers() { return triggers; }
    public CreateSonarRequest setTriggers(Map<String, Object> triggers) { this.triggers = triggers; return this; }

    public Boolean getNotifyEmail() { return notifyEmail; }
    public CreateSonarRequest setNotifyEmail(Boolean notifyEmail) { this.notifyEmail = notifyEmail; return this; }

    public Boolean getNotifySlack() { return notifySlack; }
    public CreateSonarRequest setNotifySlack(Boolean notifySlack) { this.notifySlack = notifySlack; return this; }

    public String getSlackWebhook() { return slackWebhook; }
    public CreateSonarRequest setSlackWebhook(String slackWebhook) { this.slackWebhook = slackWebhook; return this; }
}

