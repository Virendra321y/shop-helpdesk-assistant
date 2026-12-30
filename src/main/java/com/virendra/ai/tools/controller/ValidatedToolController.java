package com.virendra.ai.tools.controller;

import com.virendra.ai.tools.dto.ToolChatRequest;
import com.virendra.ai.tools.dto.ToolChatResponse;
import com.virendra.ai.tools.service.ValidatedToolService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST Controller for Level 6.2.
 *
 * Provides a separate endpoint for
 * validated order status tool calling.
 *
 * Existing Level 6.1 endpoint remains unchanged.
 */
@RestController
@RequestMapping("/api/tools")
public class ValidatedToolController {

    /**
     * Inject validated tool service.
     */
    @Autowired
    private ValidatedToolService validatedToolService;

    /**
     * Process customer question using
     * the validated order status tool.
     *
     * API:
     * POST /api/tools/validated
     *
     * @param request Customer question
     * @return Gemini-generated answer
     */
    @PostMapping("/validated")
    public ResponseEntity<ToolChatResponse> validated(
            @Valid @RequestBody ToolChatRequest request) {

        /*
         * Execute validated tool calling.
         */
        String answer = validatedToolService.chat(
                request.message()
        );

        /*
         * Return final Gemini answer.
         */
        return ResponseEntity.ok(
                new ToolChatResponse(answer)
        );
    }
}
