package com.virendra.ai.agent.integrated.controller;

import com.virendra.ai.agent.integrated.dto.IntegratedAgentRequest;
import com.virendra.ai.agent.integrated.dto.IntegratedAgentResponse;
import com.virendra.ai.agent.integrated.service.IntegratedAgentService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

/**
 * Level 7.8: Integrated Agent Controller.
 *
 * Exposes a single endpoint that combines
 * AI Planning, Java Tools and RAG.
 *
 * Existing endpoints remain unchanged.
 */
@RestController
@RequestMapping("/api/agent/integrated")
public class IntegratedAgentController {

    /**
     * Inject integrated agent service.
     */
    @Autowired
    private IntegratedAgentService integratedAgentService;

    /**
     * Processes a customer request.
     *
     * API:
     * POST /api/agent/integrated
     *
     * @param request Customer message
     * @return Integrated workflow response
     */
    @PostMapping
    public ResponseEntity<IntegratedAgentResponse> process(
            @Valid @RequestBody IntegratedAgentRequest request) {

        /*
         * Execute integrated helpdesk workflow.
         */
        IntegratedAgentResponse response =
                integratedAgentService.process(
                        request.message()
                );

        /*
         * Return combined result.
         */
        return ResponseEntity.ok(response);
    }
}
