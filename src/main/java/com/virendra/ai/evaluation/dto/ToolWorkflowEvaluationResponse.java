package com.virendra.ai.evaluation.dto;

import java.util.List;

/**
 * Level 8.3: Tool Workflow Evaluation Response.
 *
 * Fields:
 *
 * workflowStatus:
 * Status returned by AgentExecutionService.
 *
 * taskResults:
 * Actual Java business execution results.
 *
 * matchedKeywords:
 * Expected values found in task results.
 *
 * missingKeywords:
 * Expected values not found.
 *
 * score:
 * Keyword coverage percentage.
 *
 * passed:
 * True when workflow completed and
 * all expected keywords matched.
 */
public record ToolWorkflowEvaluationResponse(

        String workflowStatus,

        List<String> taskResults,

        List<String> matchedKeywords,

        List<String> missingKeywords,

        double score,

        boolean passed

) {
}
