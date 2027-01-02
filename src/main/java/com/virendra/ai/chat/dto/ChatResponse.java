package com.virendra.ai.chat.dto;

/*
 * LEVEL 1: Stateless chat response DTO.
 *
 * answer contains the final text returned by Gemini.
 * The controller serializes this record to JSON.
 */
public record ChatResponse(
        String answer
) {
}
