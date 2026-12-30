package com.virendra.ai.rag.controller;

import com.virendra.ai.rag.dto.RagRequest;
import com.virendra.ai.rag.dto.RagContextResponse;
import com.virendra.ai.rag.service.RagContextService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST Controller for Level 5.3.
 *
 * This controller exposes an API to inspect
 * the prepared RAG context and augmented prompt.
 *
 * It is useful for learning and debugging
 * the context augmentation process.
 *
 * No final AI answer is generated here.
 */
@RestController
@RequestMapping("/api/rag")
public class RagContextController {

    /**
     * Inject the context preparation service.
     *
     * RagContextService handles retrieval
     * and prompt construction.
     */
    @Autowired
    private RagContextService ragContextService;

    /**
     * Prepare RAG context for a customer question.
     *
     * API:
     * POST /api/rag/context
     *
     * Request:
     * {
     *   "question": "Can I return my laptop?"
     * }
     *
     * Response:
     * - Original question
     * - Retrieved context
     * - Prepared augmented prompt
     *
     * @param request Customer question DTO
     * @return Prepared RAG context
     */
    @PostMapping("/context")
    public ResponseEntity<RagContextResponse> prepareContext(
            @Valid @RequestBody RagRequest request) {

        /*
         * Call service to prepare the context.
         *
         * This method does not directly interact
         * with VectorStore or Gemini Chat Model.
         */
        RagContextResponse response =
                ragContextService.prepareContext(
                        request.getQuestion()
                );

        /*
         * Return the prepared context as JSON.
         */
        return ResponseEntity.ok(response);
    }
}
