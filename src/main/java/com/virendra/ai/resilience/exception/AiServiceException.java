package com.virendra.ai.resilience.exception;

import org.springframework.http.HttpStatus;

/*
  Level 8.5 - Custom AI Service Exception

  This exception stores:

  1. Application error code
  2. Safe error message
  3. Number of attempts
  4. HTTP status

  The global exception handler converts
  this exception into an HTTP response.
*/
public class AiServiceException extends RuntimeException {

    private final String errorCode;

    private final int attempts;

    private final HttpStatus httpStatus;

    /*
      Constructor for creating controlled
      AI service exceptions.
    */
    public AiServiceException(
            String errorCode,
            String message,
            int attempts,
            HttpStatus httpStatus) {

        super(message);

        this.errorCode = errorCode;
        this.attempts = attempts;
        this.httpStatus = httpStatus;
    }

    /*
      Returns application error code.
    */
    public String getErrorCode() {
        return errorCode;
    }

    /*
      Returns number of attempts.
    */
    public int getAttempts() {
        return attempts;
    }

    /*
      Returns HTTP status.
    */
    public HttpStatus getHttpStatus() {
        return httpStatus;
    }
}
