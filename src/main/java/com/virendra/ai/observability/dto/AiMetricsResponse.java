package com.virendra.ai.observability.dto;

/*
  Level 8.6 - AI Metrics Response

  Represents aggregated AI monitoring data.

  Metrics include:

  1. Total requests
  2. Successful requests
  3. Failed requests
  4. Average response time
  5. Failure percentage
  6. Input token consumption
  7. Output token consumption
*/
public record AiMetricsResponse(

        long totalRequests,

        long successfulRequests,

        long failedRequests,

        double averageResponseTimeMs,

        double failureRatePercentage,

        long totalInputTokens,

        long totalOutputTokens

) {
}
