# Reddit Insights Java SDK

Official Java SDK for the Reddit Insights API. Analyze Reddit conversations with AI-powered semantic search.

## Requirements

- Java 11 or higher

## Installation

### Maven

```xml
<dependency>
    <groupId>com.redditinsights</groupId>
    <artifactId>reddit-insights-java</artifactId>
    <version>1.0.0</version>
</dependency>
```

### Gradle

```groovy
implementation 'com.redditinsights:reddit-insights-java:1.0.0'
```

## Quick Start

```java
import com.redditinsights.RedditInsightsClient;
import com.redditinsights.model.*;

public class Example {
    public static void main(String[] args) throws Exception {
        // Initialize the client
        RedditInsightsClient client = new RedditInsightsClient("YOUR_API_KEY");

        // Semantic search
        SemanticSearchResponse results = client.semanticSearch(
            "What do young people complain about banking apps?",
            20
        );
        System.out.println("Found " + results.getData().getTotal() + " results");

        // Vector search with date filters
        VectorSearchResponse vectorResults = client.vectorSearch(
            "electric vehicle charging",
            30,
            "2025-01-01",
            "2025-01-31"
        );

        // Get trending topics
        TrendsResponse trends = client.getTrends(
            "2025-01-01",
            "2025-01-31",
            20
        );
    }
}
```

## Sonar Management (FREE Endpoints)

Sonars allow you to monitor Reddit conversations and receive alerts.

```java
import com.redditinsights.model.*;
import java.util.Map;
import java.util.HashMap;
import java.util.Arrays;

// List all sonars
SonarsResponse sonars = client.listSonars();

// Create a new sonar
Map<String, Object> triggers = new HashMap<>();
triggers.put("keywords", Arrays.asList("bug", "issue", "problem"));
triggers.put("sentiment", "negative");
triggers.put("minNewPosts", 5);

CreateSonarRequest request = new CreateSonarRequest("Product Feedback Monitor", "What do users think about our product?")
    .setDescription("Track product feedback")
    .setSchedule("daily")
    .setTriggers(triggers)
    .setNotifyEmail(true);

CreateSonarResponse sonar = client.createSonar(request);
```

## Custom Configuration

```java
import java.time.Duration;

// With custom base URL
RedditInsightsClient client = new RedditInsightsClient(
    "YOUR_API_KEY",
    "https://custom-api.example.com"
);

// With custom timeout
RedditInsightsClient client = new RedditInsightsClient(
    "YOUR_API_KEY",
    "https://reddit-insights.com",
    Duration.ofSeconds(60)
);
```

## Error Handling

```java
import com.redditinsights.exception.*;

try {
    SemanticSearchResponse results = client.semanticSearch("test query", 20);
} catch (AuthenticationException e) {
    System.out.println("Invalid API key");
} catch (RateLimitException e) {
    System.out.println("Rate limit exceeded");
} catch (ValidationException e) {
    System.out.println("Invalid request: " + e.getMessage());
} catch (ApiException e) {
    System.out.println("API error (status " + e.getStatusCode() + "): " + e.getMessage());
} catch (RedditInsightsException e) {
    System.out.println("Error: " + e.getMessage());
}
```

## Rate Limits

| Tier | Limit |
|------|-------|
| Free | 100 requests/hour |
| Pro | 10,000 requests/month |
| Enterprise | Unlimited |

## License

MIT License

## Support

For support, please visit https://reddit-insights.com or contact support@reddit-insights.com.

