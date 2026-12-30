package com.virendra.ai.evaluation.dto;

import java.util.List;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

/**
 * Level 8.3: Tool Workflow Evaluation Request.
 *
 * Fields:
 *
 * message:
 * Customer request to execute.
 *
 * expectedKeywords:
 * Expected values from business tool results.
 *
 * Example:
 *
 * Message:
 * Check order 12345 and product P101.
 *
 * Expected:
 * SHIPPED, 15
 */
public record ToolWorkflowEvaluationRequest(

        @NotBlank(message = "Message cannot be empty")
        String message,

        @NotEmpty(message = "Expected keywords cannot be empty")
        List<@NotBlank String> expectedKeywords

) {
}
