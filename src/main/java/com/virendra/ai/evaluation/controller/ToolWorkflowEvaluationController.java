package com.virendra.ai.evaluation.controller;

import com.virendra.ai.evaluation.dto.ToolWorkflowEvaluationRequest;
import com.virendra.ai.evaluation.dto.ToolWorkflowEvaluationResponse;
import com.virendra.ai.evaluation.service.ToolWorkflowEvaluationService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

/**
 * Level 8.3: Tool Workflow Evaluation Controller.
 *
 * API:
 * POST /api/evaluation/tool-workflow
 *
 * Evaluates actual Java business task results
 * from the existing agent workflow.
 */
@RestController
@RequestMapping("/api/evaluation")
public class ToolWorkflowEvaluationController {

    /**
     * Inject evaluation service.
     */
    @Autowired
    private ToolWorkflowEvaluationService evaluationService;

    /**
     * Evaluate tool workflow.
     *
     * @param request Evaluation input
     * @return Evaluation result
     */
    @PostMapping("/tool-workflow")
    public ResponseEntity<ToolWorkflowEvaluationResponse> evaluate(
            @Valid @RequestBody ToolWorkflowEvaluationRequest request) {

        /*
         * Execute workflow evaluation.
         */
        ToolWorkflowEvaluationResponse response =
                evaluationService.evaluate(request);

        /*
         * Return evaluation result.
         */
        return ResponseEntity.ok(response);
    }
}
