package com.virendra.ai.resilience.service;

import java.net.SocketTimeoutException;

import com.virendra.ai.resilience.dto.ResilientChatResponse;
import com.virendra.ai.resilience.exception.AiServiceException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

/*
  Level 8.5 - Resilient Chat Service

  Responsibilities:

  1. Call Gemini using Spring AI.
  2. Retry recognized temporary timeout failures.
  3. Apply exponential backoff.
  4. Stop after maximum attempts.
  5. Return safe errors.

  Important:

  Only read-only AI chat generation
  is performed by this service.
*/
@Service
public class ResilientChatService {

    private static final Logger logger =
            LoggerFactory.getLogger(ResilientChatService.class);

    /*
      Inject Spring AI ChatClient builder.
    */
    @Autowired
    private ChatClient.Builder chatClientBuilder;

    /*
      Maximum three total attempts.
    */
    private static final int MAX_ATTEMPTS = 3;

    /*
      Initial delay is one second.
    */
    private static final long INITIAL_DELAY_MS = 1000;

    /*
      Instructions provided to Gemini.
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
      Executes Gemini chat with retry handling.
    */
    public ResilientChatResponse chat(String message) {

        /*
          STEP 1:

          Build ChatClient using existing
          Spring AI configuration.
        */
        ChatClient chatClient = chatClientBuilder.build();

        /*
          STEP 2:

          Initialize retry delay.
        */
        long delay = INITIAL_DELAY_MS;

        /*
          STEP 3:

          Execute a maximum of three attempts.
        */
        for (int attempt = 1; attempt <= MAX_ATTEMPTS; attempt++) {

            try {

                /*
                  STEP 4:

                  Send the customer message
                  to the Gemini model.
                */
                String answer = chatClient.prompt()
                        .system(SYSTEM_PROMPT)
                        .user(message)
                        .call()
                        .content();

                /*
                  STEP 5:

                  Validate the generated answer.
                */
                if (answer == null || answer.isBlank()) {

                    throw new AiServiceException(
                            "EMPTY_AI_RESPONSE",
                            "AI service returned an empty response.",
                            attempt,
                            HttpStatus.BAD_GATEWAY
                    );
                }

                /*
                  STEP 6:

                  Return successful response.
                */
                return new ResilientChatResponse(
                        answer,
                        attempt,
                        "SUCCESS"
                );

            } catch (AiServiceException exception) {

                /*
                  Known application errors
                  must not be retried.
                */
                throw exception;

            } catch (RuntimeException exception) {

                /*
                  STEP 7:

                  Determine whether the failure
                  is a recognized temporary timeout.
                */
                boolean retryable =
                        isTransientConnectionFailure(exception);

                logger.warn(
                        "Gemini call failed. Attempt: {}, Retryable: {}, Type: {}",
                        attempt,
                        retryable,
                        exception.getClass().getSimpleName()
                );

                /*
                  STEP 8:

                  Stop immediately for
                  non-retryable errors.
                */
                if (!retryable) {

                    throw new AiServiceException(
                            "AI_REQUEST_FAILED",
                            "Unable to process the AI request.",
                            attempt,
                            HttpStatus.BAD_GATEWAY
                    );
                }

                /*
                  STEP 9:

                  Stop after maximum attempts.
                */
                if (attempt == MAX_ATTEMPTS) {

                    throw new AiServiceException(
                            "AI_SERVICE_UNAVAILABLE",
                            "AI service is temporarily unavailable. Please try again later.",
                            attempt,
                            HttpStatus.SERVICE_UNAVAILABLE
                    );
                }

                /*
                  STEP 10:

                  Wait before retrying.

                  First retry: 1 second
                  Second retry: 2 seconds
                */
                try {

                    Thread.sleep(delay);

                } catch (InterruptedException interruptedException) {

                    Thread.currentThread().interrupt();

                    throw new AiServiceException(
                            "AI_REQUEST_INTERRUPTED",
                            "AI request was interrupted.",
                            attempt,
                            HttpStatus.SERVICE_UNAVAILABLE
                    );
                }

                /*
                  Increase delay exponentially.
                */
                delay = delay * 2;
            }
        }

        /*
          Defensive fallback.
        */
        throw new AiServiceException(
                "AI_SERVICE_UNAVAILABLE",
                "AI service is unavailable.",
                MAX_ATTEMPTS,
                HttpStatus.SERVICE_UNAVAILABLE
        );
    }

    /*
      Checks the exception cause chain.

      SocketTimeoutException is treated
      as a retryable timeout failure.

      Other exception types are not
      automatically retried.
    */
    private boolean isTransientConnectionFailure(
            Throwable exception) {

        Throwable cause = exception;

        for (int depth = 0; cause != null && depth < 10; depth++) {

            if (cause instanceof SocketTimeoutException) {
                return true;
            }

            cause = cause.getCause();
        }

        return false;
    }
}
