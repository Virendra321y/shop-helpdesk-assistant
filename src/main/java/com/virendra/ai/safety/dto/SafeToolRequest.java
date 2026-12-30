package com.virendra.ai.safety.dto;

import jakarta.validation.constraints.NotBlank;

/**
 * Request DTO for safe tool calling.
 *
 * Contains a customer message.
 *
 * Empty messages are rejected.
 */
public record SafeToolRequest(

        @NotBlank(message = "Message cannot be empty")
        String message

) {
}
