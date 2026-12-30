package com.virendra.ai.agent.approval.controller;

import com.virendra.ai.agent.approval.dto.ApprovalRequest;
import com.virendra.ai.agent.approval.dto.ApprovalDecision;
import com.virendra.ai.agent.approval.dto.ApprovalResponse;

import com.virendra.ai.agent.approval.service.ApprovalService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

/**
 * Level 7.7: Human Approval Controller.
 *
 * Endpoints:
 *
 * POST /api/agent/approval/request
 * POST /api/agent/approval/{id}/decision
 * GET  /api/agent/approval/{id}
 *
 * Existing endpoints remain unchanged.
 */
@RestController
@RequestMapping("/api/agent/approval")
public class ApprovalController {

    /**
     * Inject approval service.
     */
    @Autowired
    private ApprovalService approvalService;

    /**
     * Create a pending cancellation request.
     */
    @PostMapping("/request")
    public ResponseEntity<ApprovalResponse> create(
            @Valid @RequestBody ApprovalRequest request) {

        ApprovalResponse response =
                approvalService.createRequest(request);

        return ResponseEntity.ok(response);
    }

    /**
     * Process human approval decision.
     */
    @PostMapping("/{id}/decision")
    public ResponseEntity<ApprovalResponse> decide(
            @PathVariable String id,
            @Valid @RequestBody ApprovalDecision decision) {

        ApprovalResponse response =
                approvalService.processDecision(id, decision);

        return ResponseEntity.ok(response);
    }

    /**
     * Retrieve approval status.
     */
    @GetMapping("/{id}")
    public ResponseEntity<ApprovalResponse> getStatus(
            @PathVariable String id) {

        return ResponseEntity.ok(
                approvalService.getStatus(id)
        );
    }
}
