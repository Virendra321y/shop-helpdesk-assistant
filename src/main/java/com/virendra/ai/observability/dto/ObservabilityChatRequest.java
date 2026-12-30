package com.virendra.ai.observability.dto;

import jakarta.validation.constraints.NotBlank;

/*
  Level 8.6 - Observability Chat Request

  Receives the customer message.

  Empty or blank messages are rejected
  before calling Gemini.
*/
public record ObservabilityChatRequest(

        @NotBlank(message = "Message cannot be empty")
        String message

) {
}
