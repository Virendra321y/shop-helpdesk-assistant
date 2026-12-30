package com.virendra.ai.evaluation.dto;

import java.util.List;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

/**
 * Level 8.2: RAG Quality Evaluation Request.
 *
 * Fields:
 *
 * question:
 * Customer question to evaluate.
 *
 * expectedSource:
 * Document expected to be retrieved.
 *
 * expectedKeywords:
 * Important facts expected in the answer.
 */
public record RagQualityRequest(

        @NotBlank(message = "Question cannot be empty")
        String question,

        @NotBlank(message = "Expected source cannot be empty")
        String expectedSource,

        @NotEmpty(message = "Expected keywords cannot be empty")
        List<@NotBlank String> expectedKeywords

) {
}
