package com.virendra.ai.observability.service;

import java.util.concurrent.atomic.AtomicLong;

import com.virendra.ai.observability.dto.AiMetricsResponse;

import org.springframework.stereotype.Service;

/*
  Level 8.6 - AI Metrics Service

  Responsibilities:

  1. Count total AI requests.
  2. Count successful requests.
  3. Count failed requests.
  4. Track response times.
  5. Track token consumption.
  6. Calculate average latency.
  7. Calculate failure percentage.

  AtomicLong provides thread-safe counters.

  Metrics are stored in application memory.
*/
@Service
public class AiMetricsService {

    /*
      Total number of AI requests.
    */
    private final AtomicLong totalRequests = new AtomicLong();

    /*
      Number of successful requests.
    */
    private final AtomicLong successfulRequests = new AtomicLong();

    /*
      Number of failed requests.
    */
    private final AtomicLong failedRequests = new AtomicLong();

    /*
      Total response time across all requests.
    */
    private final AtomicLong totalResponseTimeMs = new AtomicLong();

    /*
      Total input tokens consumed.
    */
    private final AtomicLong totalInputTokens = new AtomicLong();

    /*
      Total output tokens generated.
    */
    private final AtomicLong totalOutputTokens = new AtomicLong();

    /*
      Records successful Gemini execution.
    */
    public void recordSuccess(
            long responseTimeMs,
            long inputTokens,
            long outputTokens) {

        totalRequests.incrementAndGet();

        successfulRequests.incrementAndGet();

        totalResponseTimeMs.addAndGet(responseTimeMs);

        totalInputTokens.addAndGet(inputTokens);

        totalOutputTokens.addAndGet(outputTokens);
    }

    /*
      Records failed Gemini execution.
    */
    public void recordFailure(long responseTimeMs) {

        totalRequests.incrementAndGet();

        failedRequests.incrementAndGet();

        totalResponseTimeMs.addAndGet(responseTimeMs);
    }

    /*
      Returns aggregated monitoring metrics.
    */
    public AiMetricsResponse getMetrics() {

        long total = totalRequests.get();

        long success = successfulRequests.get();

        long failure = failedRequests.get();

        /*
          Calculate average response time.

          Prevent division by zero.
        */
        double averageResponseTime =
                total == 0
                        ? 0
                        : (double) totalResponseTimeMs.get() / total;

        /*
          Calculate failure percentage.
        */
        double failureRate =
                total == 0
                        ? 0
                        : (failure * 100.0) / total;

        /*
          Return aggregated metrics.
        */
        return new AiMetricsResponse(
                total,
                success,
                failure,
                averageResponseTime,
                failureRate,
                totalInputTokens.get(),
                totalOutputTokens.get()
        );
    }
}
