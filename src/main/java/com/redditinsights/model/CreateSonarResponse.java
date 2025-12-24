package com.redditinsights.model;

/**
 * Response from create sonar endpoint
 */
public class CreateSonarResponse {
    private boolean success;
    private CreateSonarData data;
    private String error;

    public boolean isSuccess() { return success; }
    public void setSuccess(boolean success) { this.success = success; }

    public CreateSonarData getData() { return data; }
    public void setData(CreateSonarData data) { this.data = data; }

    public String getError() { return error; }
    public void setError(String error) { this.error = error; }

    public static class CreateSonarData {
        private Sonar sonar;

        public Sonar getSonar() { return sonar; }
        public void setSonar(Sonar sonar) { this.sonar = sonar; }
    }
}

