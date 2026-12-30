package com.virendra.ai.observability.service;

import com.virendra.ai.observability.dto.ObservabilityChatResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.model.ChatResponse;

import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.messages.UserMessage;

import org.springframework.ai.chat.metadata.Usage;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.TimeUnit;

/*
  Level 8.6 - Observability Service

  Responsibilities:

  1. Call Gemini through Spring AI.
  2. Measure response time.
  3. Extract token usage metadata.
  4. Record successful requests.
  5. Record failed requests.
  6. Return AI response with metrics.

  This implementation uses ChatModel
  to access ChatResponse metadata.
*/
@Service
public class ObservabilityService {

    private static final Logger logger =
            LoggerFactory.getLogger(ObservabilityService.class);

    /*
      Inject configured Gemini ChatModel.
    */
    @Autowired
    private ChatModel chatModel;

    /*
      Inject metrics tracking service.
    */
    @Autowired
    private AiMetricsService aiMetricsService;

    /*
      System instructions for Gemini.
    */
    private static final String SYSTEM_PROMPT = """
            You are a Shop Helpdesk Assistant.

            Rules:

            1. Respond politely in simple Hindi.
            2. Keep answers short and clear.
            3. Do not invent shop policies.
            4. If information is unavailable, say so.
            """;

    /*
      Executes monitored Gemini chat.
    */
    public ObservabilityChatResponse chat(String message) {

        /*
          STEP 1:

          Capture start time.

          nanoTime is appropriate for
          measuring elapsed execution time.
        */
        long startTime = System.nanoTime();

        try {

            /*
              STEP 2:

              Create system and user messages.
            */
            SystemMessage systemMessage =
                    new SystemMessage(SYSTEM_PROMPT);

            UserMessage userMessage =
                    new UserMessage(message);

            /*
              STEP 3:

              Create Spring AI prompt.
            */
            Prompt prompt = new Prompt(
                    List.of(systemMessage, userMessage)
            );

            /*
              STEP 4:

              Execute Gemini model.
            */
            ChatResponse response = chatModel.call(prompt);

            /*
              STEP 5:

              Validate model response.
            */
            if (response == null
                    || response.getResult() == null
                    || response.getResult().getOutput() == null) {

                throw new IllegalStateException(
                        "Gemini returned an invalid response"
                );
            }

            /*
              STEP 6:

              Extract generated answer.
            */
            String answer =
                    response.getResult()
                            .getOutput()
                            .getText();

            if (answer == null || answer.isBlank()) {

                throw new IllegalStateException(
                        "Gemini returned an empty answer"
                );
            }

            /*
              STEP 7:

              Calculate elapsed response time.
            */
            long responseTimeMs = TimeUnit.NANOSECONDS.toMillis(
                    System.nanoTime() - startTime
            );

            /*
              STEP 8:

              Initialize token counters.

              Token metadata may be unavailable.
            */
            long inputTokens = 0;
            long outputTokens = 0;
            long totalTokens = 0;

            /*
              STEP 9:

              Extract token usage metadata.
            */
            if (response.getMetadata() != null) {

                Usage usage = response.getMetadata().getUsage();

                if (usage != null) {

                    inputTokens = usage.getPromptTokens();

                    outputTokens = usage.getCompletionTokens();

                    totalTokens = usage.getTotalTokens();
                }
            }

            /*
              STEP 10:

              Record successful execution.
            */
            aiMetricsService.recordSuccess(
                    responseTimeMs,
                    inputTokens,
                    outputTokens
            );

            /*
              STEP 11:

              Log safe monitoring information.

              Customer message and generated answer
              are intentionally not logged.
            */
            logger.info(
                    "Gemini success. DurationMs: {}, InputTokens: {}, OutputTokens: {}",
                    responseTimeMs,
                    inputTokens,
                    outputTokens
            );

            /*
              STEP 12:

              Return monitored response.
            */
            return new ObservabilityChatResponse(
                    answer,
                    responseTimeMs,
                    inputTokens,
                    outputTokens,
                    totalTokens,
                    "SUCCESS"
            );

        } catch (RuntimeException exception) {

            /*
              STEP 13:

              Calculate failed request duration.
            */
            long responseTimeMs = TimeUnit.NANOSECONDS.toMillis(
                    System.nanoTime() - startTime
            );

            /*
              STEP 14:

              Record failed execution.
            */
            aiMetricsService.recordFailure(responseTimeMs);

            /*
              STEP 15:

              Log exception type without
              exposing customer content.
            */
            logger.error(
                    "Gemini request failed. DurationMs: {}, ErrorType: {}",
                    responseTimeMs,
                    exception.getClass().getSimpleName()
            );

            /*
              STEP 16:

              Return a safe error message.

              Raw Gemini exception details
              are not returned to the client.
            */
            throw new IllegalStateException(
                    "AI service is temporarily unavailable."
            );
        }
    }
}
