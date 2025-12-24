package com.redditinsights.exception;

/**
 * Exception thrown when rate limit is exceeded (429)
 */
public class RateLimitException extends RedditInsightsException {
    public RateLimitException(String message) {
        super(message);
    }
}

