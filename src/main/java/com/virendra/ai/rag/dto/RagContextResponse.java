package com.virendra.ai.rag.dto;

/**
 * DTO used to return the prepared RAG context.
 *
 * Level 5.3 does not generate an AI answer.
 * It only prepares the information that will
 * later be sent to the Gemini Chat Model.
 *
 * Fields:
 *
 * question:
 * Original customer question.
 *
 * context:
 * Relevant information retrieved from the
 * Vector Store and formatted as text.
 *
 * augmentedPrompt:
 * Final prepared prompt containing instructions,
 * retrieved context, and customer question.
 */
public record RagContextResponse(

        String question,

        String context,

        String augmentedPrompt

) {
}
