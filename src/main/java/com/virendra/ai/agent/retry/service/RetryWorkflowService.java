package com.virendra.ai.agent.retry.service;

import com.virendra.ai.agent.execution.dto.AgentExecutionResponse;
import com.virendra.ai.agent.execution.service.AgentExecutionService;
import com.virendra.ai.agent.retry.dto.RetryWorkflowResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Level 7.6: Retry Workflow Service.
 *
 * This service provides a bounded retry mechanism
 * for the existing Level 7.4 execution workflow.
 *
 * Features:
 *
 * 1. Maximum three execution attempts.
 * 2. One-second delay between retries.
 * 3. Execution attempt tracking.
 * 4. Controlled failure responses.
 *
 * Important:
 *
 * This implementation is intended for learning.
 * It retries the complete workflow.
 *
 * Do not use whole-workflow retries for payment,
 * refund, or other state-changing operations.
 */
@Service
public class RetryWorkflowService {

    /**
     * Logger for workflow execution.
     */
    private static final Logger logger =
            LoggerFactory.getLogger(RetryWorkflowService.class);

    /**
     * Inject existing Level 7.4 execution service.
     */
    @Autowired
    private AgentExecutionService agentExecutionService;

    /**
     * Maximum total attempts.
     *
     * Includes the initial execution.
     */
    private static final int MAX_ATTEMPTS = 3;

    /**
     * Delay between retries in milliseconds.
     */
    private static final long RETRY_DELAY_MS = 1000;

    /**
     * Executes the workflow with bounded retries.
     *
     * @param message Customer request
     * @return Retry workflow result
     */
    public RetryWorkflowResponse executeWithRetry(String message) {

        /*
         * Initialize execution attempt counter.
         */
        int attempts = 0;

        /*
         * Execute until successful or until
         * maximum attempts are reached.
         */
        while (attempts < MAX_ATTEMPTS) {

            attempts++;

            try {

                /*
                 * Execute existing Level 7.4 workflow.
                 *
                 * This workflow may call Gemini
                 * more than once.
                 */
                AgentExecutionResponse result =
                        agentExecutionService.execute(message);

                /*
                 * Check the business workflow status.
                 *
                 * A returned response does not
                 * automatically mean success.
                 */
                if (!"COMPLETED".equals(result.workflowStatus())) {

                    return new RetryWorkflowResponse(
                            result.workflowStatus(),
                            attempts,
                            "Workflow did not complete successfully",
                            result
                    );
                }

                /*
                 * Return successful execution.
                 */
                return new RetryWorkflowResponse(
                        "COMPLETED",
                        attempts,
                        "Workflow completed successfully",
                        result
                );

            } catch (Exception exception) {

                /*
                 * Log the failure type.
                 *
                 * Avoid logging API keys,
                 * customer messages or sensitive data.
                 */
                logger.warn(
                        "Workflow attempt {} failed: {}",
                        attempts,
                        exception.getClass().getSimpleName()
                );

                /*
                 * Stop after maximum attempts.
                 */
                if (attempts >= MAX_ATTEMPTS) {

                    return new RetryWorkflowResponse(
                            "FAILED",
                            attempts,
                            "Workflow failed after maximum attempts",
                            null
                    );
                }

                /*
                 * Wait before retrying.
                 *
                 * This blocks the current thread.
                 */
                try {

                    Thread.sleep(RETRY_DELAY_MS);

                } catch (InterruptedException interruptedException) {

                    /*
                     * Restore interruption flag.
                     */
                    Thread.currentThread().interrupt();

                    return new RetryWorkflowResponse(
                            "FAILED",
                            attempts,
                            "Workflow execution interrupted",
                            null
                    );
                }
            }
        }

        /*
         * Defensive fallback.
         */
        return new RetryWorkflowResponse(
                "FAILED",
                attempts,
                "Workflow execution failed",
                null
        );
    }
}
