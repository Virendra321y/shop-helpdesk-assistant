package com.virendra.ai.agent.workflow.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

/**
 * Request DTO for Level 7.1 Workflow.
 *
 * Contains:
 *
 * 1. orderId:
 *    Customer order identifier.
 *
 * 2. complaint:
 *    Customer's complaint message.
 *
 * Validation:
 *
 * Order ID must contain exactly five digits.
 * Complaint must not be blank.
 */
public record WorkflowRequest(

        @NotBlank(message = "Order ID is required")
        @Pattern(
                regexp = "[0-9]{5}",
                message = "Order ID must contain exactly five digits"
        )
        String orderId,

        @NotBlank(message = "Complaint cannot be empty")
        String complaint

) {
}
