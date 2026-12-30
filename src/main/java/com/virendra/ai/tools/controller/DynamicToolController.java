package com.virendra.ai.tools.controller;

import com.virendra.ai.tools.dto.ToolChatRequest;
import com.virendra.ai.tools.dto.ToolChatResponse;
import com.virendra.ai.tools.service.DynamicToolService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST Controller for Level 6.3.
 *
 * Provides an endpoint for testing
 * dynamic selection among multiple tools.
 *
 * Existing endpoints remain unchanged.
 */
@RestController
@RequestMapping("/api/tools")
public class DynamicToolController {

    /**
     * Inject dynamic tool selection service.
     */
    @Autowired
    private DynamicToolService dynamicToolService;

    /**
     * Process a customer question.
     *
     * API:
     * POST /api/tools/dynamic
     *
     * @param request Customer question
     * @return Gemini-generated answer
     */
    @PostMapping("/dynamic")
    public ResponseEntity<ToolChatResponse> dynamic(
            @Valid @RequestBody ToolChatRequest request) {

        /*
         * Execute Gemini with multiple tools.
         */
        String answer = dynamicToolService.chat(
                request.message()
        );

        /*
         * Return final response.
         */
        return ResponseEntity.ok(
                new ToolChatResponse(answer)
        );
    }
}
