package com.virendra.ai.rag.controller;

import com.virendra.ai.rag.dto.RagEvaluationRequest;
import com.virendra.ai.rag.dto.RagEvaluationResponse;
import com.virendra.ai.rag.service.RagEvaluationService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST Controller for Level 5.5 RAG Evaluation.
 *
 * This controller exposes an endpoint
 * to evaluate Gemini-generated RAG answers.
 *
 * It is intended for development and testing.
 *
 * It should not be publicly exposed
 * in a production environment.
 */
@RestController
@RequestMapping("/api/rag")
public class RagEvaluationController {

    /**
     * Injects the evaluation service.
     *
     * This service performs keyword-based
     * evaluation of generated answers.
     */
    @Autowired
    private RagEvaluationService ragEvaluationService;

    /**
     * Evaluates a RAG-generated answer.
     *
     * API:
     * POST /api/rag/evaluate
     *
     * Request contains:
     * - Customer question
     * - Expected keywords
     *
     * Response contains:
     * - Actual AI answer
     * - Matched keywords
     * - Missing keywords
     * - Score
     * - Pass/fail status
     *
     * @param request Evaluation request
     * @return Evaluation result
     */
    @PostMapping("/evaluate")
    public ResponseEntity<RagEvaluationResponse> evaluate(
            @Valid @RequestBody RagEvaluationRequest request) {

        /*
         * Execute evaluation using service.
         */
        RagEvaluationResponse response =
                ragEvaluationService.evaluate(request);

        /*
         * Return evaluation result as JSON.
         */
        return ResponseEntity.ok(response);
    }
}
