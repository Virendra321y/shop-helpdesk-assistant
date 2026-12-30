package com.virendra.ai.resilience.exception;

import com.virendra.ai.resilience.dto.ApiErrorResponse;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/*
  Level 8.5 - Global Exception Handler

  Converts AiServiceException into
  a controlled HTTP error response.

  Internal stack traces are not
  returned to the customer.
*/
@RestControllerAdvice
public class ResilienceExceptionHandler {

    /*
      Handles application AI service errors.
    */
    @ExceptionHandler(AiServiceException.class)
    public ResponseEntity<ApiErrorResponse> handleAiError(
            AiServiceException exception) {

        /*
          STEP 1:

          Create safe error response.
        */
        ApiErrorResponse response = new ApiErrorResponse(
                exception.getErrorCode(),
                exception.getMessage(),
                exception.getAttempts()
        );

        /*
          STEP 2:

          Return appropriate HTTP status.
        */
        return ResponseEntity
                .status(exception.getHttpStatus())
                .body(response);
    }
}
