package com.virendra.ai.resilience.dto;

import jakarta.validation.constraints.NotBlank;

/*
  Level 8.5 - Resilient Chat Request

  This DTO receives the customer message.

  Validation:
  Message must not be null, empty or blank.
*/
public record ResilientChatRequest(

        @NotBlank(message = "Message cannot be empty")
        String message

) {
}
