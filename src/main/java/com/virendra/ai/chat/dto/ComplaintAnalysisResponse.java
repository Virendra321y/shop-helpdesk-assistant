package com.virendra.ai.chat.dto;

/*
 * LEVEL 3: Structured complaint analysis response DTO.
 *
 * category: supported complaint type.
 * priority: LOW, MEDIUM or HIGH.
 * summary: short complaint summary without invented facts.
 *
 * .entity(...) converts model JSON into this Java record.
 * ComplaintAnalysisService still validates every value.
 */
public record ComplaintAnalysisResponse(
        String category,
        String priority,
        String summary
) {
}
