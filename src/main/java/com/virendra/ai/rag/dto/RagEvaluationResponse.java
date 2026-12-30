package com.virendra.ai.rag.dto;

import java.util.List;

/**
 * Response DTO for RAG Evaluation.
 *
 * Fields:
 *
 * question:
 * Original customer question.
 *
 * actualAnswer:
 * Gemini-generated answer.
 *
 * expectedKeywords:
 * Keywords expected in the answer.
 *
 * matchedKeywords:
 * Keywords found in the actual answer.
 *
 * missingKeywords:
 * Keywords not found in the actual answer.
 *
 * score:
 * Percentage of expected keywords matched.
 *
 * passed:
 * True when all expected keywords are present.
 *
 * Important:
 * This is a lexical evaluation, not a
 * semantic correctness guarantee.
 */
public record RagEvaluationResponse(

        String question,

        String actualAnswer,

        List<String> expectedKeywords,

        List<String> matchedKeywords,

        List<String> missingKeywords,

        double score,

        boolean passed

) {
}
