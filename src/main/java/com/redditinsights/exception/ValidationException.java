package com.redditinsights.exception;

/**
 * Exception thrown when request validation fails (400)
 */
public class ValidationException extends RedditInsightsException {
    public ValidationException(String message) {
        super(message);
    }
}

