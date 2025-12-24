package com.redditinsights.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * A single search result
 */
public class SearchResult {
    private String id;
    private String title;
    private String content;
    private String subreddit;
    private int upvotes;
    private int comments;
    private String created;
    private Double relevance;
    @JsonProperty("similarity_score")
    private Double similarityScore;
    private String sentiment;
    private String url;

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public String getSubreddit() { return subreddit; }
    public void setSubreddit(String subreddit) { this.subreddit = subreddit; }

    public int getUpvotes() { return upvotes; }
    public void setUpvotes(int upvotes) { this.upvotes = upvotes; }

    public int getComments() { return comments; }
    public void setComments(int comments) { this.comments = comments; }

    public String getCreated() { return created; }
    public void setCreated(String created) { this.created = created; }

    public Double getRelevance() { return relevance; }
    public void setRelevance(Double relevance) { this.relevance = relevance; }

    public Double getSimilarityScore() { return similarityScore; }
    public void setSimilarityScore(Double similarityScore) { this.similarityScore = similarityScore; }

    public String getSentiment() { return sentiment; }
    public void setSentiment(String sentiment) { this.sentiment = sentiment; }

    public String getUrl() { return url; }
    public void setUrl(String url) { this.url = url; }
}

