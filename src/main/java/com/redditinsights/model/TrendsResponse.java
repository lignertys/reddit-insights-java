package com.redditinsights.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Response from trends endpoint
 */
public class TrendsResponse {
    private boolean success;
    private TrendsData data;
    private String error;

    public boolean isSuccess() { return success; }
    public void setSuccess(boolean success) { this.success = success; }

    public TrendsData getData() { return data; }
    public void setData(TrendsData data) { this.data = data; }

    public String getError() { return error; }
    public void setError(String error) { this.error = error; }

    public static class TrendsData {
        private List<TrendTopic> trends;
        private int total;
        @JsonProperty("date_range")
        private DateRange dateRange;
        @JsonProperty("processing_time_ms")
        private int processingTimeMs;

        public List<TrendTopic> getTrends() { return trends; }
        public void setTrends(List<TrendTopic> trends) { this.trends = trends; }

        public int getTotal() { return total; }
        public void setTotal(int total) { this.total = total; }

        public DateRange getDateRange() { return dateRange; }
        public void setDateRange(DateRange dateRange) { this.dateRange = dateRange; }

        public int getProcessingTimeMs() { return processingTimeMs; }
        public void setProcessingTimeMs(int processingTimeMs) { this.processingTimeMs = processingTimeMs; }
    }

    public static class DateRange {
        private String start;
        private String end;

        public String getStart() { return start; }
        public void setStart(String start) { this.start = start; }

        public String getEnd() { return end; }
        public void setEnd(String end) { this.end = end; }
    }

    public static class TrendTopic {
        private String id;
        private String topic;
        @JsonProperty("post_count")
        private int postCount;
        @JsonProperty("total_upvotes")
        private int totalUpvotes;
        @JsonProperty("total_comments")
        private int totalComments;
        @JsonProperty("avg_sentiment")
        private double avgSentiment;
        @JsonProperty("top_subreddits")
        private List<String> topSubreddits;
        @JsonProperty("trending_keywords")
        private List<String> trendingKeywords;
        @JsonProperty("trend_score")
        private double trendScore;
        @JsonProperty("growth_rate")
        private double growthRate;

        public String getId() { return id; }
        public void setId(String id) { this.id = id; }

        public String getTopic() { return topic; }
        public void setTopic(String topic) { this.topic = topic; }

        public int getPostCount() { return postCount; }
        public void setPostCount(int postCount) { this.postCount = postCount; }

        public int getTotalUpvotes() { return totalUpvotes; }
        public void setTotalUpvotes(int totalUpvotes) { this.totalUpvotes = totalUpvotes; }

        public int getTotalComments() { return totalComments; }
        public void setTotalComments(int totalComments) { this.totalComments = totalComments; }

        public double getAvgSentiment() { return avgSentiment; }
        public void setAvgSentiment(double avgSentiment) { this.avgSentiment = avgSentiment; }

        public List<String> getTopSubreddits() { return topSubreddits; }
        public void setTopSubreddits(List<String> topSubreddits) { this.topSubreddits = topSubreddits; }

        public List<String> getTrendingKeywords() { return trendingKeywords; }
        public void setTrendingKeywords(List<String> trendingKeywords) { this.trendingKeywords = trendingKeywords; }

        public double getTrendScore() { return trendScore; }
        public void setTrendScore(double trendScore) { this.trendScore = trendScore; }

        public double getGrowthRate() { return growthRate; }
        public void setGrowthRate(double growthRate) { this.growthRate = growthRate; }
    }
}

