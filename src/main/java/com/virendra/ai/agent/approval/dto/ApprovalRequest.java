package com.virendra.ai.agent.approval.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

/**
 * Request DTO for cancellation approval.
 *
 * Contains:
 *
 * orderId:
 * Customer order identifier.
 *
 * reason:
 * Reason for requesting cancellation.
 *
 * Validation:
 *
 * Order ID must contain exactly five digits.
 * Reason must not be blank.
 */
public record ApprovalRequest(

        @NotBlank(message = "Order ID is required")
        @Pattern(
                regexp = "[0-9]{5}",
                message = "Order ID must contain exactly five digits"
        )
        String orderId,

        @NotBlank(message = "Reason cannot be empty")
        String reason

) {
}
