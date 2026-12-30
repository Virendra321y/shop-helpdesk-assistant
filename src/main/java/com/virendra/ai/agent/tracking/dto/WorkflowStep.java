package com.virendra.ai.agent.tracking.dto;

/**
 * Represents one step in a workflow.
 *
 * Each workflow step contains:
 *
 * stepName:
 * Name of the business operation.
 *
 * status:
 * Execution status of the step.
 *
 * details:
 * Short explanation of the result.
 *
 * Possible statuses:
 *
 * NOT_STARTED
 * COMPLETED
 * FAILED
 * SKIPPED
 */
public record WorkflowStep(

        String stepName,

        String status,

        String details

) {
}
