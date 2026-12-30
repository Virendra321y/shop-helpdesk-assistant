package com.virendra.ai.coordination.dto;

/**
 * Response DTO for Level 6.5.
 *
 * Contains the final answer generated
 * by Gemini after tool execution.
 */
public record CoordinatedToolResponse(

        String answer

) {
}
