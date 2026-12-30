package com.virendra.ai.evaluation.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import com.virendra.ai.agent.execution.dto.AgentExecutionResponse;
import com.virendra.ai.agent.execution.dto.TaskExecutionResult;
import com.virendra.ai.agent.execution.service.AgentExecutionService;

import com.virendra.ai.evaluation.dto.ToolWorkflowEvaluationRequest;
import com.virendra.ai.evaluation.dto.ToolWorkflowEvaluationResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Level 8.3: Tool Workflow Evaluation Service.
 *
 * Responsibilities:
 *
 * 1. Execute the existing agent workflow.
 * 2. Collect actual Java task results.
 * 3. Compare results with expected keywords.
 * 4. Calculate evaluation score.
 * 5. Return pass/fail result.
 *
 * This evaluates business results,
 * not just Gemini's final natural-language answer.
 */
@Service
public class ToolWorkflowEvaluationService {

    /**
     * Reuse existing Level 7.4 execution service.
     */
    @Autowired
    private AgentExecutionService agentExecutionService;

    /**
     * Evaluate tool and workflow behavior.
     *
     * @param request Evaluation input
     * @return Evaluation result
     */
    public ToolWorkflowEvaluationResponse evaluate(
            ToolWorkflowEvaluationRequest request) {

        /*
         * STEP 1: Execute existing agent workflow.
         *
         * Gemini generates a plan.
         * Java executes allowed business methods.
         */
        AgentExecutionResponse executionResponse =
                agentExecutionService.execute(
                        request.message()
                );

        /*
         * STEP 2: Extract actual task results.
         *
         * We evaluate Java business outputs.
         *
         * This is more reliable than checking
         * only Gemini's final answer.
         */
        List<String> actualResults = executionResponse.taskResults()
                .stream()
                .map(TaskExecutionResult::result)
                .toList();

        /*
         * STEP 3: Combine results for comparison.
         */
        String combinedResults =
                String.join(" ", actualResults)
                        .toLowerCase(Locale.ROOT);

        /*
         * STEP 4: Prepare evaluation lists.
         */
        List<String> matchedKeywords = new ArrayList<>();
        List<String> missingKeywords = new ArrayList<>();

        /*
         * STEP 5: Compare expected values.
         */
        for (String keyword : request.expectedKeywords()) {

            String normalizedKeyword =
                    keyword.toLowerCase(Locale.ROOT);

            if (combinedResults.contains(normalizedKeyword)) {

                matchedKeywords.add(keyword);

            } else {

                missingKeywords.add(keyword);
            }
        }

        /*
         * STEP 6: Calculate keyword coverage.
         */
        double score =
                (matchedKeywords.size() * 100.0)
                        / request.expectedKeywords().size();

        /*
         * STEP 7: Determine pass/fail.
         *
         * Workflow must be COMPLETED.
         * All expected values must be present.
         */
        boolean passed =
                "COMPLETED".equals(executionResponse.workflowStatus())
                        && missingKeywords.isEmpty();

        /*
         * STEP 8: Return evaluation response.
         */
        return new ToolWorkflowEvaluationResponse(
                executionResponse.workflowStatus(),
                actualResults,
                matchedKeywords,
                missingKeywords,
                score,
                passed
        );
    }
}
