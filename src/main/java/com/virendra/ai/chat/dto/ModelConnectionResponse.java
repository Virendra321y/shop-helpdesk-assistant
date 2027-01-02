package com.virendra.ai.chat.dto;

/*
 * LEVEL 0: Gemini model connection test response DTO.
 *
 * answer contains the model-generated test response.
 * status indicates that the application completed the
 * model request successfully.
 */
public record ModelConnectionResponse(
        String answer,
        String status
) {
}
