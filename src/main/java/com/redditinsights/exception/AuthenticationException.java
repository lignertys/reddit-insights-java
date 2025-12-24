package com.redditinsights.exception;

/**
 * Exception thrown when authentication fails (401)
 */
public class AuthenticationException extends RedditInsightsException {
    public AuthenticationException(String message) {
        super(message);
    }
}

