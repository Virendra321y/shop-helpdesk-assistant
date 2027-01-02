package com.virendra.ai.chat.dto;

import jakarta.validation.constraints.NotBlank;

/*
 * LEVEL 4: Conversation memory request DTO.
 *
 * conversationId selects one isolated memory history.
 * message is the new customer turn added to that history.
 * Both values must contain text.
 */
public record MemoryChatRequest(

        @NotBlank(message = "Conversation ID cannot be empty")
        String conversationId,

        @NotBlank(message = "Message cannot be empty")
        String message
) {
}
