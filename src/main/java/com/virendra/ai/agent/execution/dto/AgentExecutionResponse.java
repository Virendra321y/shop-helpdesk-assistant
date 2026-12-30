package com.virendra.ai.agent.execution.dto;

import java.util.List;

/**
 * Final response for Level 7.4.
 *
 * Contains:
 *
 * 1. Original customer message.
 * 2. Validated execution plan.
 * 3. Individual task execution results.
 * 4. Gemini-generated final answer.
 * 5. Overall workflow status.
 */
public record AgentExecutionResponse(

        String message,

        List<ExecutableTask> plan,

        List<TaskExecutionResult> taskResults,

        String finalAnswer,

        String workflowStatus

) {
}
