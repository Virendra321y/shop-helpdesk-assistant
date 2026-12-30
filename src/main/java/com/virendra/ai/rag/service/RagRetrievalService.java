package com.virendra.ai.rag.service;

import java.util.List;
import java.util.Map;

import com.virendra.ai.rag.dto.RetrievedDocumentResponse;

import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RagRetrievalService {

    /**
     * VectorStore contains document chunks and their embeddings.
     *
     * The embeddings were generated during Level 5.1
     * by DocumentIngestionService.
     *
     * Spring automatically injects the VectorStore bean
     * configured inside RagConfig.
     */
    @Autowired
    private VectorStore vectorStore;

    /**
     * Retrieves the most relevant document chunks
     * based on the customer's question.
     *
     * Internal process:
     *
     * 1. Receive the customer question.
     *
     * 2. Create a SearchRequest containing:
     *    - Customer question
     *    - Maximum number of results (topK)
     *
     * 3. VectorStore converts the question into an
     *    embedding using the configured EmbeddingModel.
     *
     * 4. The question embedding is compared with
     *    the stored document embeddings.
     *
     * 5. The most relevant document chunks are returned.
     *
     * 6. Convert Spring AI Document objects into
     *    simple response DTOs.
     *
     * @param question Customer's question
     * @return List of relevant document chunks
     */
    public List<RetrievedDocumentResponse> searchDocuments(
            String question) {

        /*
         * SearchRequest controls the similarity search.
         *
         * query:
         * The customer's question.
         *
         * topK:
         * Maximum number of matching chunks to retrieve.
         *
         * We use topK = 3 for our learning project.
         */
        SearchRequest searchRequest = SearchRequest.builder()
                .query(question)
                .topK(3)
                .build();

        /*
         * Execute semantic similarity search.
         *
         * This is the main retrieval operation.
         *
         * VectorStore uses the configured Gemini
         * EmbeddingModel to embed the question
         * and find relevant stored document chunks.
         */
        List<Document> documents =
                vectorStore.similaritySearch(searchRequest);

        /*
         * Convert retrieved Spring AI Documents
         * into response DTOs.
         *
         * Each Document can contain:
         * - Text content
         * - Metadata
         * - Similarity score
         */
        return documents.stream()
                .map(document -> {

                    /*
                     * Metadata contains additional information
                     * about the document.
                     *
                     * The source key may be available when
                     * the document reader adds source metadata.
                     */
                    Map<String, Object> metadata =
                            document.getMetadata();

                    String source = String.valueOf(
                            metadata.getOrDefault(
                                    "source",
                                    "unknown"
                            )
                    );

                    /*
                     * Similarity score may be unavailable
                     * depending on the VectorStore implementation.
                     */
                    Double score = document.getScore();

                    return new RetrievedDocumentResponse(
                            document.getText(),
                            source,
                            score
                    );
                })
                .toList();
    }
}
