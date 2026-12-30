package com.virendra.ai.coordination.controller;

import com.virendra.ai.coordination.dto.CoordinatedToolRequest;
import com.virendra.ai.coordination.dto.CoordinatedToolResponse;
import com.virendra.ai.coordination.service.CoordinatedToolService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * LEVEL 6.5: Coordinated Tool Controller
 *
 * This controller exposes a separate REST endpoint
 * for handling customer questions that may require
 * multiple Java tools.
 *
 * Existing endpoints remain unchanged.
 */
@RestController
@RequestMapping("/api/coordination")
public class CoordinatedToolController {

    /**
     * Injects the CoordinatedToolService.
     *
     * Spring automatically provides the service
     * instance using dependency injection.
     */
    @Autowired
    private CoordinatedToolService coordinatedToolService;

    /**
     * Processes a customer message.
     *
     * API:
     * POST /api/coordination/chat
     *
     * Execution flow:
     *
     * 1. Receive customer request.
     * 2. Validate the request DTO.
     * 3. Call CoordinatedToolService.
     * 4. Return the Gemini-generated answer.
     *
     * @param request Customer question
     * @return Combined Gemini-generated answer
     */
    @PostMapping("/chat")
    public ResponseEntity<CoordinatedToolResponse> chat(
            @Valid @RequestBody CoordinatedToolRequest request) {

        /*
         * Call the service to process the customer message.
         *
         * The service communicates with Gemini
         * and provides the registered Java tools.
         */
        String answer = coordinatedToolService.chat(
                request.message()
        );

        /*
         * Return the final answer as an HTTP 200 response.
         */
        return ResponseEntity.ok(
                new CoordinatedToolResponse(answer)
        );
    }
}
