package com.virendra.ai.tools.dto;

/**
 * Response DTO for Tool Calling.
 *
 * Contains the final answer generated
 * by the Gemini Chat Model.
 *
 * The answer may be based on the result
 * returned by a registered Java tool.
 */
public record ToolChatResponse(

        String answer

) {
}
