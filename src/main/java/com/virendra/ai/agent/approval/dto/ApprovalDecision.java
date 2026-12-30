package com.virendra.ai.agent.approval.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

/**
 * Represents a human approval decision.
 *
 * Supported decisions:
 *
 * APPROVE
 * REJECT
 *
 * Only these values are accepted.
 */
public record ApprovalDecision(

        @NotBlank(message = "Decision is required")
        @Pattern(
                regexp = "APPROVE|REJECT",
                message = "Decision must be APPROVE or REJECT"
        )
        String decision

) {
}
