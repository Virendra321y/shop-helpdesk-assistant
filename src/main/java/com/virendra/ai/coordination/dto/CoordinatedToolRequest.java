package com.virendra.ai.coordination.dto;

import jakarta.validation.constraints.NotBlank;

/**
 * Request DTO for Level 6.5.
 *
 * Contains the customer's natural-language
 * question.
 *
 * One message may require multiple tools.
 */
public record CoordinatedToolRequest(

        @NotBlank(message = "Message cannot be empty")
        String message

) {
}
