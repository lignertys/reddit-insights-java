package com.redditinsights.model;

import java.util.List;

/**
 * Response from list sonars endpoint
 */
public class SonarsResponse {
    private boolean success;
    private SonarsData data;
    private String error;

    public boolean isSuccess() { return success; }
    public void setSuccess(boolean success) { this.success = success; }

    public SonarsData getData() { return data; }
    public void setData(SonarsData data) { this.data = data; }

    public String getError() { return error; }
    public void setError(String error) { this.error = error; }

    public static class SonarsData {
        private List<Sonar> sonars;

        public List<Sonar> getSonars() { return sonars; }
        public void setSonars(List<Sonar> sonars) { this.sonars = sonars; }
    }
}

