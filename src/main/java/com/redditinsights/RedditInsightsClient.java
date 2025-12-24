package com.redditinsights;

import com.redditinsights.exception.*;
import com.redditinsights.model.*;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.DeserializationFeature;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

/**
 * Reddit Insights API Client
 */
public class RedditInsightsClient {
    private static final String DEFAULT_BASE_URL = "https://reddit-insights.com";
    private static final Duration DEFAULT_TIMEOUT = Duration.ofSeconds(30);

    private final String apiKey;
    private final String baseUrl;
    private final HttpClient httpClient;
    private final ObjectMapper objectMapper;

    public RedditInsightsClient(String apiKey) {
        this(apiKey, DEFAULT_BASE_URL, DEFAULT_TIMEOUT);
    }

    public RedditInsightsClient(String apiKey, String baseUrl) {
        this(apiKey, baseUrl, DEFAULT_TIMEOUT);
    }

    public RedditInsightsClient(String apiKey, String baseUrl, Duration timeout) {
        this.apiKey = apiKey;
        this.baseUrl = baseUrl.replaceAll("/$", "");
        this.httpClient = HttpClient.newBuilder()
                .connectTimeout(timeout)
                .build();
        this.objectMapper = new ObjectMapper()
                .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
    }

    private <T> T doRequest(String method, String endpoint, Object body, Class<T> responseType)
            throws RedditInsightsException {
        try {
            HttpRequest.Builder requestBuilder = HttpRequest.newBuilder()
                    .uri(URI.create(baseUrl + endpoint))
                    .header("Authorization", "Bearer " + apiKey)
                    .header("Content-Type", "application/json")
                    .header("User-Agent", "reddit-insights-java/1.0.0");

            if ("POST".equals(method) && body != null) {
                String jsonBody = objectMapper.writeValueAsString(body);
                requestBuilder.POST(HttpRequest.BodyPublishers.ofString(jsonBody));
            } else {
                requestBuilder.GET();
            }

            HttpResponse<String> response = httpClient.send(
                    requestBuilder.build(),
                    HttpResponse.BodyHandlers.ofString()
            );

            return handleResponse(response, responseType);
        } catch (IOException | InterruptedException e) {
            throw new RedditInsightsException("Request failed: " + e.getMessage());
        }
    }

    private <T> T handleResponse(HttpResponse<String> response, Class<T> responseType)
            throws RedditInsightsException {
        int statusCode = response.statusCode();
        String body = response.body();

        if (statusCode >= 200 && statusCode < 300) {
            try {
                return objectMapper.readValue(body, responseType);
            } catch (IOException e) {
                throw new RedditInsightsException("Failed to parse response: " + e.getMessage());
            }
        }

        String errorMessage = extractErrorMessage(body);

        switch (statusCode) {
            case 401:
                throw new AuthenticationException(errorMessage);
            case 429:
                throw new RateLimitException(errorMessage);
            case 400:
                throw new ValidationException(errorMessage);
            default:
                throw new ApiException(statusCode, errorMessage);
        }
    }

    private String extractErrorMessage(String body) {
        try {
            Map<?, ?> errorMap = objectMapper.readValue(body, Map.class);
            Object error = errorMap.get("error");
            return error != null ? error.toString() : "Unknown error";
        } catch (IOException e) {
            return "Unknown error";
        }
    }

    /**
     * Perform AI-powered semantic search on Reddit conversations.
     */
    public SemanticSearchResponse semanticSearch(String query, int limit) throws RedditInsightsException {
        Map<String, Object> body = new HashMap<>();
        body.put("query", query);
        body.put("limit", limit > 0 ? limit : 20);
        return doRequest("POST", "/api/v1/search/semantic", body, SemanticSearchResponse.class);
    }

    /**
     * Perform vector similarity search on Reddit posts.
     */
    public VectorSearchResponse vectorSearch(String query, int limit, String startDate, String endDate)
            throws RedditInsightsException {
        Map<String, Object> body = new HashMap<>();
        body.put("query", query);
        body.put("limit", limit > 0 ? limit : 30);
        if (startDate != null) body.put("start_date", startDate);
        if (endDate != null) body.put("end_date", endDate);
        return doRequest("POST", "/api/v1/search/vector", body, VectorSearchResponse.class);
    }

    /**
     * Discover trending topics on Reddit.
     */
    public TrendsResponse getTrends(String startDate, String endDate, int limit)
            throws RedditInsightsException {
        Map<String, Object> body = new HashMap<>();
        body.put("limit", limit > 0 ? limit : 20);
        if (startDate != null) body.put("start_date", startDate);
        if (endDate != null) body.put("end_date", endDate);
        return doRequest("POST", "/api/v1/trends", body, TrendsResponse.class);
    }

    /**
     * List all monitoring sonars (FREE endpoint).
     */
    public SonarsResponse listSonars() throws RedditInsightsException {
        return doRequest("GET", "/api/v1/sonars", null, SonarsResponse.class);
    }

    /**
     * Create a new monitoring sonar (FREE endpoint).
     */
    public CreateSonarResponse createSonar(CreateSonarRequest request) throws RedditInsightsException {
        return doRequest("POST", "/api/v1/sonars", request, CreateSonarResponse.class);
    }
}

