package com.virendra.ai.evaluation.dto;

import java.util.List;

/**
 * Level 8.1: Answer Evaluation Response.
 *
 * Fields:
 *
 * score:
 * Percentage of expected keywords found.
 *
 * passed:
 * True when all expected keywords match.
 *
 * matchedKeywords:
 * Keywords present in the actual answer.
 *
 * missingKeywords:
 * Keywords absent from the actual answer.
 */
public record AnswerEvaluationResponse(

        double score,

        boolean passed,

        List<String> matchedKeywords,

        List<String> missingKeywords

) {
}
