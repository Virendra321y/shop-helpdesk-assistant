package com.virendra.ai.evaluation.dto;

import java.util.List;

/**
 * Level 8.2: RAG Quality Evaluation Response.
 *
 * Fields:
 *
 * question:
 * Original customer question.
 *
 * retrievedSources:
 * Documents returned by similarity search.
 *
 * sourceMatched:
 * Whether expected document was retrieved.
 *
 * actualAnswer:
 * Gemini-generated answer.
 *
 * answerScore:
 * Keyword coverage percentage.
 *
 * answerPassed:
 * True when all expected keywords matched.
 *
 * overallPassed:
 * True when source and keyword checks pass.
 */
public record RagQualityResponse(

        String question,

        List<String> retrievedSources,

        boolean sourceMatched,

        String actualAnswer,

        double answerScore,

        boolean answerPassed,

        boolean overallPassed

) {
}
