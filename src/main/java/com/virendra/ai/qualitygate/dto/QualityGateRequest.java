package com.virendra.ai.qualitygate.dto;

import java.util.List;

import com.virendra.ai.regression.dto.AiTestCase;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;

// Level 8.8 - Quality Gate Request
//
// testCases:
// Regression test cases to execute.
//
// criticalTestIds:
// Tests that must pass for release approval.
//
// If a critical test fails or encounters an error,
// the release must be blocked.

public record QualityGateRequest(

        @NotEmpty(message = "Test cases cannot be empty")
        List<@Valid AiTestCase> testCases,

        List<@NotEmpty String> criticalTestIds

) {
}
