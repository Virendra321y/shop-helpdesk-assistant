package com.virendra.ai.agent.tracking.dto;

import java.util.List;

/**
 * Response DTO for Level 7.2.
 *
 * Contains:
 *
 * workflowId:
 * Unique identifier for this execution.
 *
 * orderId:
 * Customer order identifier.
 *
 * orderStatus:
 * Result of Java order lookup.
 *
 * complaintSummary:
 * Gemini-generated complaint summary.
 *
 * finalAnswer:
 * Gemini-generated customer response.
 *
 * workflowStatus:
 * Overall workflow execution status.
 *
 * steps:
 * Individual workflow step results.
 */
public record TrackedWorkflowResponse(

        String workflowId,

        String orderId,

        String orderStatus,

        String complaintSummary,

        String finalAnswer,

        String workflowStatus,

        List<WorkflowStep> steps

) {
}
