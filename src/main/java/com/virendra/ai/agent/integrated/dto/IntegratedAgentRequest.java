package com.virendra.ai.agent.integrated.dto;

import jakarta.validation.constraints.NotBlank;

/**
 * Level 7.8: Integrated Agent Request.
 *
 * Contains a customer's natural-language request.
 *
 * The request may include:
 *
 * 1. Order status question.
 * 2. Product availability question.
 * 3. Return policy question.
 */
public record IntegratedAgentRequest(

        @NotBlank(message = "Message cannot be empty")
        String message

) {
}
