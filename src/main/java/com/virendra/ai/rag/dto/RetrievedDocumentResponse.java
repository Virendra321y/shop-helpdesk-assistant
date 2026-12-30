package com.virendra.ai.rag.dto;

/**
 * DTO used to return a document retrieved from the Vector Store.
 *
 * In RAG, documents are divided into smaller chunks.
 * Each chunk contains information that may be relevant
 * to the customer's question.
 *
 * This DTO contains:
 *
 * 1. content:
 *    Actual text retrieved from the document.
 *
 * 2. source:
 *    Name of the document from which the content came.
 *
 * 3. score:
 *    Similarity score returned by the Vector Store.
 *
 * This class is used only for Level 5.2 retrieval.
 */
public record RetrievedDocumentResponse(

        String content,

        String source,

        Double score

) {
}
