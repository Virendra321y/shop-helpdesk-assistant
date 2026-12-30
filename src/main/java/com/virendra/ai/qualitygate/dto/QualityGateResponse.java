package com.virendra.ai.qualitygate.dto;

import java.util.List;

import com.virendra.ai.regression.dto.AiRegressionReport;

// Level 8.8 - Quality Gate Response
//
// decision:
// APPROVED or BLOCKED.
//
// regressionReport:
// Complete Level 8.7 regression report.
//
// violations:
// Failed quality gate rules.
//
// message:
// Final release readiness explanation.

public record QualityGateResponse(

        String decision,

        AiRegressionReport regressionReport,

        List<QualityGateViolation> violations,

        String message

) {
}
