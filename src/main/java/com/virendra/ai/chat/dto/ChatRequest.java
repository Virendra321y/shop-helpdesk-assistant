package com.virendra.ai.chat.dto;

import jakarta.validation.constraints.NotBlank;

/*
 * LEVEL 1: Stateless chat request DTO.
 *
 * message is the one customer question sent to Gemini.
 * @NotBlank rejects null, empty and whitespace-only values.
 */
public record ChatRequest(

        @NotBlank(message = "Message cannot be empty")
        String message
) {
}
