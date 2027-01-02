package com.virendra.ai.chat.dto;

/*
 * LEVEL 4: Conversation memory response DTO.
 *
 * conversationId confirms which memory history was used.
 * answer contains the final Gemini response for this turn.
 */
public record MemoryChatResponse(
        String conversationId,
        String answer
) {
}
