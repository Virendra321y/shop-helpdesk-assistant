package com.virendra.ai.agent.retry.dto;

import com.virendra.ai.agent.execution.dto.AgentExecutionResponse;

/**
 * Level 7.6: Retry Workflow Response.
 *
 * Fields:
 *
 * status:
 * COMPLETED, FAILED, or REJECTED.
 *
 * attempts:
 * Number of execution attempts performed.
 *
 * message:
 * Human-readable execution result.
 *
 * executionResult:
 * Final successful workflow result.
 *
 * On failure, executionResult is null.
 */
public record RetryWorkflowResponse(

        String status,

        int attempts,

        String message,

        AgentExecutionResponse executionResult

) {
}
