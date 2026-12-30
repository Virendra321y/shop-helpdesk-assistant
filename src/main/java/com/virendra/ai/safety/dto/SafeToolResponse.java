package com.virendra.ai.safety.dto;

/**
 * Response DTO for safe tool calling.
 *
 * Contains the final Gemini-generated answer.
 */
public record SafeToolResponse(

        String answer

) {
}
