package com.virendra.ai.tools.dto;

import jakarta.validation.constraints.NotBlank;

/**
 * Request DTO for Tool Calling.
 *
 * Contains the customer's natural-language
 * question.
 *
 * Example:
 *
 * "What is the status of order 12345?"
 */
public record ToolChatRequest(

        @NotBlank(message = "Message cannot be empty")
        String message

) {
}
