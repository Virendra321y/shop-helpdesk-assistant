package com.virendra.ai.qualitygate.controller;

import com.virendra.ai.qualitygate.dto.QualityGateRequest;
import com.virendra.ai.qualitygate.dto.QualityGateResponse;

import com.virendra.ai.qualitygate.service.QualityGateService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// Level 8.8 - Quality Gate Controller
//
// Endpoint:
//
// POST /api/quality-gate/evaluate
//
// Responsibilities:
//
// 1. Receive regression test cases.
// 2. Validate request.
// 3. Execute quality gate evaluation.
// 4. Return release decision.

@RestController
@RequestMapping("/api/quality-gate")
public class QualityGateController {

    // Inject quality gate service.

    @Autowired
    private QualityGateService qualityGateService;

    // Execute quality gate evaluation.

    @PostMapping("/evaluate")
    public ResponseEntity<QualityGateResponse> evaluate(
            @Valid @RequestBody QualityGateRequest request) {

        // STEP 1: Execute quality gate evaluation.

        QualityGateResponse response =
                qualityGateService.evaluate(request);

        // STEP 2: Return release decision.

        return ResponseEntity.ok(response);
    }
}
