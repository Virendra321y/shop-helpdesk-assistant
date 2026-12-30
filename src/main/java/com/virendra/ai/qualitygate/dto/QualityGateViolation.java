package com.virendra.ai.qualitygate.dto;

// Level 8.8 - Quality Gate Violation
//
// rule:
// Name of the failed quality rule.
//
// message:
// Explanation of why the rule failed.

public record QualityGateViolation(

        String rule,

        String message

) {
}
