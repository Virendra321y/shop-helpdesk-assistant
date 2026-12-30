package com.virendra.ai.tools.security.controller;

import com.virendra.ai.tools.dto.ToolChatRequest;
import com.virendra.ai.tools.dto.ToolChatResponse;
import com.virendra.ai.tools.security.service.SecureToolService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

/**
 * LEVEL 6.4: Secure Tool Controller
 *
 * Exposes a separate endpoint for
 * validating tool-calling behavior.
 *
 * Existing Level 6.1-6.3 endpoints
 * remain unchanged.
 */
@RestController
@RequestMapping("/api/tools")
public class SecureToolController {

    /**
     * Spring injects the service bean.
     *
     * This is normal Dependency Injection.
     */
    @Autowired
    private SecureToolService secureToolService;

    /**
     * Handles customer messages.
     *
     * API:
     * POST /api/tools/secure
     *
     * @Valid checks request DTO constraints.
     *
     * Tool arguments are validated separately
     * inside SecureOrderStatusTool.
     *
     * @param request Customer question
     * @return Gemini-generated response
     */
    @PostMapping("/secure")
    public ResponseEntity<ToolChatResponse> chat(
            @Valid @RequestBody ToolChatRequest request) {

        /*
         * Delegate message processing
         * to the service layer.
         */
        String answer = secureToolService.chat(
                request.message()
        );

        /*
         * Return the final response as JSON.
         */
        return ResponseEntity.ok(
                new ToolChatResponse(answer)
        );
    }
}
