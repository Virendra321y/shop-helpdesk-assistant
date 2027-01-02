package com.virendra.ai.chat.dto;

import jakarta.validation.constraints.NotBlank;

/*
 * LEVEL 3: Structured complaint analysis request DTO.
 *
 * complaint contains natural-language customer text.
 * The model analyzes this text, but Java validates the
 * resulting category and priority values.
 */
public record ComplaintAnalysisRequest(

        @NotBlank(message = "Complaint cannot be empty")
        String complaint
) {
}
