package com.virendra.ai.agent.state.service;

import java.util.UUID;

import com.virendra.ai.agent.execution.dto.AgentExecutionResponse;
import com.virendra.ai.agent.execution.service.AgentExecutionService;

import com.virendra.ai.agent.state.dto.AgentStateResponse;
import com.virendra.ai.agent.state.repository.InMemoryAgentStateRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Level 7.5: Agent State Management Service.
 *
 * Responsibilities:
 *
 * 1. Generate workflow ID.
 * 2. Store initial workflow state.
 * 3. Execute Level 7.4 workflow.
 * 4. Update workflow state after execution.
 * 5. Retrieve workflow state by ID.
 *
 * This is a synchronous implementation.
 */
@Service
public class AgentStateService {

    /**
     * Reuse existing Level 7.4 execution service.
     */
    @Autowired
    private AgentExecutionService agentExecutionService;

    /**
     * Inject in-memory state repository.
     */
    @Autowired
    private InMemoryAgentStateRepository repository;

    /**
     * Starts a workflow and stores its state.
     *
     * @param message Customer request
     * @return Final workflow state
     */
    public AgentStateResponse startWorkflow(String message) {

        /*
         * STEP 1: Generate unique workflow ID.
         */
        String workflowId = UUID.randomUUID().toString();

        /*
         * STEP 2: Save initial state.
         *
         * Workflow has been created.
         */
        repository.save(new AgentStateResponse(
                workflowId,
                "CREATED",
                "NOT_STARTED",
                0,
                0,
                ""
        ));

        /*
         * STEP 3: Update workflow to RUNNING.
         */
        repository.save(new AgentStateResponse(
                workflowId,
                "RUNNING",
                "PLAN_EXECUTION",
                0,
                0,
                ""
        ));

        /*
         * STEP 4: Execute Level 7.4 workflow.
         *
         * This call blocks until the workflow
         * completes or throws an exception.
         */
        try {

            AgentExecutionResponse result =
                    agentExecutionService.execute(message);

            /*
             * STEP 5: Count executed tasks.
             *
             * This counts task results, not necessarily
             * successful business operations.
             */
            int completedTasks = result.taskResults().size();

            int totalTasks = result.plan().size();

            /*
             * STEP 6: Determine workflow status.
             *
             * Preserve the status returned by
             * the execution service.
             */
            String status = result.workflowStatus();

            /*
             * STEP 7: Save final state.
             */
            AgentStateResponse finalState = new AgentStateResponse(
                    workflowId,
                    status,
                    "FINISHED",
                    completedTasks,
                    totalTasks,
                    result.finalAnswer()
            );

            repository.save(finalState);

            return finalState;

        } catch (Exception exception) {

            /*
             * Handle unexpected workflow failure.
             *
             * Do not expose internal exception details.
             */
            AgentStateResponse failedState = new AgentStateResponse(
                    workflowId,
                    "FAILED",
                    "ERROR",
                    0,
                    0,
                    "Workflow execution failed"
            );

            repository.save(failedState);

            return failedState;
        }
    }

    /**
     * Retrieves a previously stored workflow state.
     *
     * @param workflowId Workflow identifier
     * @return Stored workflow state
     */
    public AgentStateResponse getWorkflowState(String workflowId) {

        return repository.findById(workflowId)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Workflow not found"
                        )
                );
    }
}
