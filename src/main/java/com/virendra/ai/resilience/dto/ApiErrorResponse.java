package com.virendra.ai.resilience.dto;

/*
  Level 8.5 - API Error Response

  Returns controlled error information.

  Internal exception details are not
  exposed to the customer.
*/
public record ApiErrorResponse(

        String errorCode,

        String message,

        int attempts

) {
}
