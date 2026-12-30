package com.virendra.ai.tools.controller;

import com.virendra.ai.tools.dto.ToolChatRequest;
import com.virendra.ai.tools.dto.ToolChatResponse;
import com.virendra.ai.tools.service.ToolChatService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST Controller for Level 6.1 Tool Calling.
 *
 * This controller exposes a separate endpoint
 * for tool-enabled conversations.
 *
 * Existing RAG endpoints remain unchanged.
 */
@RestController
@RequestMapping("/api/tools")
public class ToolChatController {

    /**
     * Inject the Tool Calling service.
     */
    @Autowired
    private ToolChatService toolChatService;

    /**
     * Process customer question using Gemini
     * and registered Java tools.
     *
     * API:
     * POST /api/tools/chat
     *
     * @param request Customer question
     * @return Gemini-generated answer
     */
    @PostMapping("/chat")
    public ResponseEntity<ToolChatResponse> chat(
            @Valid @RequestBody ToolChatRequest request) {

        /*
         * Execute tool-enabled conversation.
         */
        String answer = toolChatService.chatWithTools(
                request.message()
        );

        /*
         * Return the final answer.
         */
        return ResponseEntity.ok(
                new ToolChatResponse(answer)
        );
    }
}
