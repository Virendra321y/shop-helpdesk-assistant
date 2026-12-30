package com.virendra.ai.agent.execution.dto;

/**
 * Represents the result of one executed task.
 *
 * Fields:
 *
 * taskType:
 * Type of operation executed.
 *
 * status:
 * COMPLETED, FAILED, or SKIPPED.
 *
 * result:
 * Business result returned by Java.
 */
public record TaskExecutionResult(

        String taskType,

        String status,

        String result

) {
}
