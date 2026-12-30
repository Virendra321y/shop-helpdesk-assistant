package com.virendra.ai.agent.retry.controller;

import com.virendra.ai.agent.planning.dto.PlanningRequest;
import com.virendra.ai.agent.retry.dto.RetryWorkflowResponse;
import com.virendra.ai.agent.retry.service.RetryWorkflowService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

/**
 * Level 7.6: Retry Workflow Controller.
 *
 * Exposes an endpoint for bounded workflow retries.
 *
 * Existing endpoints remain unchanged.
 */
@RestController
@RequestMapping("/api/agent/retry")
public class RetryWorkflowController {

    /**
     * Inject retry workflow service.
     */
    @Autowired
    private RetryWorkflowService retryWorkflowService;

    /**
     * Execute workflow with retry handling.
     *
     * API:
     * POST /api/agent/retry/execute
     *
     * @param request Customer message
     * @return Retry execution result
     */
    @PostMapping("/execute")
    public ResponseEntity<RetryWorkflowResponse> execute(
            @Valid @RequestBody PlanningRequest request) {

        /*
         * Execute workflow with bounded retries.
         */
        RetryWorkflowResponse response =
                retryWorkflowService.executeWithRetry(
                        request.message()
                );

        /*
         * Return execution result.
         */
        return ResponseEntity.ok(response);
    }
}
