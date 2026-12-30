package com.virendra.ai.agent.workflow.controller;

import com.virendra.ai.agent.workflow.dto.WorkflowRequest;
import com.virendra.ai.agent.workflow.dto.WorkflowResponse;
import com.virendra.ai.agent.workflow.service.HelpdeskWorkflowService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

/**
 * LEVEL 7.1: Helpdesk Workflow Controller.
 *
 * Exposes a separate REST endpoint
 * for Java-controlled workflows.
 *
 * Existing RAG and Tool Calling
 * endpoints remain unchanged.
 */
@RestController
@RequestMapping("/api/agent/workflow")
public class HelpdeskWorkflowController {

    /**
     * Inject workflow service.
     */
    @Autowired
    private HelpdeskWorkflowService helpdeskWorkflowService;

    /**
     * Executes helpdesk workflow.
     *
     * API:
     * POST /api/agent/workflow
     *
     * @param request Customer complaint and order ID
     * @return Workflow result
     */
    @PostMapping
    public ResponseEntity<WorkflowResponse> execute(
            @Valid @RequestBody WorkflowRequest request) {

        /*
         * Execute fixed Java workflow.
         */
        WorkflowResponse response =
                helpdeskWorkflowService.executeWorkflow(request);

        /*
         * Return workflow result.
         */
        return ResponseEntity.ok(response);
    }
}
