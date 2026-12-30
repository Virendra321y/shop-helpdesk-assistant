package com.virendra.ai.agent.planning.controller;

import com.virendra.ai.agent.planning.dto.PlanningRequest;
import com.virendra.ai.agent.planning.dto.PlanningResponse;
import com.virendra.ai.agent.planning.service.PlanningService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Level 7.3: AI Planning Controller.
 *
 * This controller receives customer requests
 * and generates structured task plans using Gemini.
 *
 * Responsibilities:
 * 1. Receive and validate the customer request.
 * 2. Call the PlanningService.
 * 3. Return the generated task plan as JSON.
 *
 * Important:
 * This controller does not execute Java tools.
 */
@RestController
@RequestMapping("/api/agent/planning")
public class PlanningController {

    /**
     * Injects PlanningService using Spring Dependency Injection.
     */
    @Autowired
    private PlanningService planningService;

    /**
     * Generates a task plan from a customer message.
     *
     * API Endpoint:
     * POST /api/agent/planning
     *
     * @param request Customer message
     * @return Structured planning response
     */
    @PostMapping
    public ResponseEntity<PlanningResponse> plan(
            @Valid @RequestBody PlanningRequest request) {

        /*
         * Step 1: Get the customer message from the request DTO.
         */
        String message = request.message();

        /*
         * Step 2: Call PlanningService to generate the task plan.
         *
         * Gemini analyzes the request.
         * Java validates the supported task types.
         */
        PlanningResponse response = planningService.createPlan(message);

        /*
         * Step 3: Return the structured plan as JSON.
         */
        return ResponseEntity.ok(response);
    }
}
