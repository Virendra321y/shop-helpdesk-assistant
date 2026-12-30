package com.virendra.ai.safety.controller;

import com.virendra.ai.safety.dto.SafeToolRequest;
import com.virendra.ai.safety.dto.SafeToolResponse;
import com.virendra.ai.safety.service.SafeToolService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

/**
 * LEVEL 6.6: Safe Tool Controller
 *
 * Exposes a separate endpoint for
 * safe tool-calling experiments.
 *
 * Existing endpoints remain unchanged.
 */
@RestController
@RequestMapping("/api/safety")
public class SafeToolController {

    /**
     * Inject safe tool service.
     */
    @Autowired
    private SafeToolService safeToolService;

    /**
     * Process a customer question.
     *
     * API:
     * POST /api/safety/chat
     *
     * @param request Customer message
     * @return Final Gemini-generated answer
     */
    @PostMapping("/chat")
    public ResponseEntity<SafeToolResponse> chat(
            @Valid @RequestBody SafeToolRequest request) {

        /*
         * Execute safe tool-enabled conversation.
         */
        String answer = safeToolService.chat(
                request.message()
        );

        /*
         * Return final response.
         */
        return ResponseEntity.ok(
                new SafeToolResponse(answer)
        );
    }
}
