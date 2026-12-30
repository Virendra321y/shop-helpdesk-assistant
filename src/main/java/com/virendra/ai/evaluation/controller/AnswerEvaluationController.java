package com.virendra.ai.evaluation.controller;

import com.virendra.ai.evaluation.dto.AnswerEvaluationRequest;
import com.virendra.ai.evaluation.dto.AnswerEvaluationResponse;
import com.virendra.ai.evaluation.service.AnswerEvaluationService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

/**
 * Level 8.1: Answer Evaluation Controller.
 *
 * Exposes a REST endpoint for evaluating
 * an existing AI-generated answer.
 *
 * No Gemini API call is made.
 */
@RestController
@RequestMapping("/api/evaluation")
public class AnswerEvaluationController {

    /**
     * Inject answer evaluation service.
     */
    @Autowired
    private AnswerEvaluationService answerEvaluationService;

    /**
     * Evaluate an AI answer.
     *
     * API:
     * POST /api/evaluation/answer
     *
     * @param request Evaluation input
     * @return Evaluation result
     */
    @PostMapping("/answer")
    public ResponseEntity<AnswerEvaluationResponse> evaluate(
            @Valid @RequestBody AnswerEvaluationRequest request) {

        /*
         * Execute evaluation business logic.
         */
        AnswerEvaluationResponse response =
                answerEvaluationService.evaluate(request);

        /*
         * Return evaluation result.
         */
        return ResponseEntity.ok(response);
    }
}
