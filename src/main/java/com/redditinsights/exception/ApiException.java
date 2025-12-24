package com.redditinsights.exception;

/**
 * Exception thrown when API returns an error
 */
public class ApiException extends RedditInsightsException {
    private final int statusCode;

    public ApiException(int statusCode, String message) {
        super(message);
        this.statusCode = statusCode;
    }

    public int getStatusCode() {
        return statusCode;
    }
}

