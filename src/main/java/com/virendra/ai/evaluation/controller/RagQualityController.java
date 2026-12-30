package com.virendra.ai.evaluation.controller;

import com.virendra.ai.evaluation.dto.RagQualityRequest;
import com.virendra.ai.evaluation.dto.RagQualityResponse;
import com.virendra.ai.evaluation.service.RagQualityService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

/**
 * Level 8.2: RAG Quality Evaluation Controller.
 *
 * API:
 * POST /api/evaluation/rag
 *
 * Evaluates document retrieval and
 * Gemini-generated answer quality.
 */
@RestController
@RequestMapping("/api/evaluation")
public class RagQualityController {

    /**
     * Inject RAG quality evaluation service.
     */
    @Autowired
    private RagQualityService ragQualityService;

    /**
     * Evaluate RAG quality.
     *
     * @param request Evaluation expectations
     * @return Combined evaluation result
     */
    @PostMapping("/rag")
    public ResponseEntity<RagQualityResponse> evaluate(
            @Valid @RequestBody RagQualityRequest request) {

        /*
         * Execute RAG evaluation.
         */
        RagQualityResponse response =
                ragQualityService.evaluate(request);

        /*
         * Return evaluation result.
         */
        return ResponseEntity.ok(response);
    }
}
