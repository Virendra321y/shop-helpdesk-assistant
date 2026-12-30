package com.virendra.ai.rag.dto;

import java.util.List;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

/**
 * Request DTO for Level 5.5 RAG Evaluation.
 *
 * This DTO contains:
 *
 * 1. question:
 *    Customer question to evaluate.
 *
 * 2. expectedKeywords:
 *    Important words or phrases that should
 *    appear in the AI-generated answer.
 *
 * Example:
 *
 * Question:
 * "What is the return period?"
 *
 * Expected Keywords:
 * ["7 days", "return"]
 *
 * We use keyword-based evaluation only
 * for initial learning and testing.
 */
public record RagEvaluationRequest(

        @NotBlank(message = "Question cannot be empty")
        String question,

        @NotEmpty(message = "Expected keywords cannot be empty")
        List<@NotBlank String> expectedKeywords

) {
}
