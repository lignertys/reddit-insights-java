package com.redditinsights.exception;

/**
 * Base exception for Reddit Insights SDK
 */
public class RedditInsightsException extends Exception {
    public RedditInsightsException(String message) {
        super(message);
    }

    public RedditInsightsException(String message, Throwable cause) {
        super(message, cause);
    }
}

