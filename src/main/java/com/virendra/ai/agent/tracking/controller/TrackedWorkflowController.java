package com.virendra.ai.agent.tracking.controller;

import com.virendra.ai.agent.workflow.dto.WorkflowRequest;
import com.virendra.ai.agent.tracking.dto.TrackedWorkflowResponse;
import com.virendra.ai.agent.tracking.service.TrackedWorkflowService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

/**
 * LEVEL 7.2: Tracked Workflow Controller.
 *
 * Exposes a separate endpoint for
 * multi-step workflow execution.
 *
 * Existing Level 7.1 endpoint
 * remains unchanged.
 */
@RestController
@RequestMapping("/api/agent/workflow")
public class TrackedWorkflowController {

    /**
     * Inject tracked workflow service.
     */
    @Autowired
    private TrackedWorkflowService trackedWorkflowService;

    /**
     * Execute tracked workflow.
     *
     * API:
     * POST /api/agent/workflow/tracked
     *
     * @param request Customer order and complaint
     * @return Workflow result with step statuses
     */
    @PostMapping("/tracked")
    public ResponseEntity<TrackedWorkflowResponse> execute(
            @Valid @RequestBody WorkflowRequest request) {

        /*
         * Execute fixed multi-step workflow.
         */
        TrackedWorkflowResponse response =
                trackedWorkflowService.executeWorkflow(request);

        /*
         * Return workflow result.
         */
        return ResponseEntity.ok(response);
    }
}
