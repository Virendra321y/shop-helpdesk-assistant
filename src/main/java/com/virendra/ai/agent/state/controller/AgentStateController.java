package com.virendra.ai.agent.state.controller;

import com.virendra.ai.agent.planning.dto.PlanningRequest;
import com.virendra.ai.agent.state.dto.AgentStateResponse;
import com.virendra.ai.agent.state.service.AgentStateService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

/**
 * Level 7.5: Agent State Controller.
 *
 * Endpoints:
 *
 * POST /api/agent/state/start
 * GET  /api/agent/state/{workflowId}
 *
 * Existing endpoints remain unchanged.
 */
@RestController
@RequestMapping("/api/agent/state")
public class AgentStateController {

    /**
     * Inject state management service.
     */
    @Autowired
    private AgentStateService agentStateService;

    /**
     * Starts a workflow and returns its final state.
     *
     * @param request Customer message
     * @return Workflow state
     */
    @PostMapping("/start")
    public ResponseEntity<AgentStateResponse> start(
            @Valid @RequestBody PlanningRequest request) {

        AgentStateResponse response =
                agentStateService.startWorkflow(
                        request.message()
                );

        return ResponseEntity.ok(response);
    }

    /**
     * Retrieves stored workflow state.
     *
     * @param workflowId Workflow identifier
     * @return Stored state
     */
    @GetMapping("/{workflowId}")
    public ResponseEntity<AgentStateResponse> getState(
            @PathVariable String workflowId) {

        AgentStateResponse response =
                agentStateService.getWorkflowState(workflowId);

        return ResponseEntity.ok(response);
    }
}
