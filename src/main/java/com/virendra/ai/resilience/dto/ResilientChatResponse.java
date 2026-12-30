package com.virendra.ai.resilience.dto;

/*
  Level 8.5 - Resilient Chat Response

  answer:
  Gemini generated answer.

  attempts:
  Number of attempts performed.

  status:
  SUCCESS when the AI response is generated.
*/
public record ResilientChatResponse(

        String answer,

        int attempts,

        String status

) {
}
