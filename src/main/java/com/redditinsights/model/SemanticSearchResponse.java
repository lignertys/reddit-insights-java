package com.redditinsights.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Response from semantic search endpoint
 */
public class SemanticSearchResponse {
    private boolean success;
    private SemanticSearchData data;
    private String error;

    public boolean isSuccess() { return success; }
    public void setSuccess(boolean success) { this.success = success; }

    public SemanticSearchData getData() { return data; }
    public void setData(SemanticSearchData data) { this.data = data; }

    public String getError() { return error; }
    public void setError(String error) { this.error = error; }

    public static class SemanticSearchData {
        private String query;
        private List<SearchResult> results;
        private int total;
        @JsonProperty("processing_time_ms")
        private int processingTimeMs;
        @JsonProperty("ai_summary")
        private String aiSummary;

        public String getQuery() { return query; }
        public void setQuery(String query) { this.query = query; }

        public List<SearchResult> getResults() { return results; }
        public void setResults(List<SearchResult> results) { this.results = results; }

        public int getTotal() { return total; }
        public void setTotal(int total) { this.total = total; }

        public int getProcessingTimeMs() { return processingTimeMs; }
        public void setProcessingTimeMs(int processingTimeMs) { this.processingTimeMs = processingTimeMs; }

        public String getAiSummary() { return aiSummary; }
        public void setAiSummary(String aiSummary) { this.aiSummary = aiSummary; }
    }
}

