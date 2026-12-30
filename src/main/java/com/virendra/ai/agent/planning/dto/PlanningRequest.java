package com.virendra.ai.agent.planning.dto;

import jakarta.validation.constraints.NotBlank;

/**
 * Request DTO for Level 7.3 AI Planning.
 *
 * Contains the customer's natural-language
 * request.
 *
 * Example:
 *
 * "Check order 12345 and product P101."
 */
public record PlanningRequest(

        @NotBlank(message = "Message cannot be empty")
        String message

) {
}
