package com.virendra.ai.rag.controller;

import java.util.List;

import com.virendra.ai.rag.dto.RagRequest;
import com.virendra.ai.rag.dto.RetrievedDocumentResponse;
import com.virendra.ai.rag.service.RagRetrievalService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST Controller for Level 5.2 Retrieval.
 *
 * This controller provides an endpoint that searches
 * the Vector Store for relevant document chunks.
 *
 * Unlike the normal RAG chat endpoint,
 * this endpoint does not generate an AI answer.
 *
 * It only returns the retrieved document information.
 */
@RestController
@RequestMapping("/api/rag")
public class RagRetrievalController {

    /**
     * Injects the retrieval service.
     *
     * The service contains the actual
     * VectorStore similarity search logic.
     */
    @Autowired
    private RagRetrievalService ragRetrievalService;

    /**
     * Searches documents based on a customer question.
     *
     * API:
     * POST /api/rag/search
     *
     * Request:
     * {
     *   "question": "Can I return my laptop?"
     * }
     *
     * Response:
     * A list of relevant document chunks.
     *
     * @param request Contains the customer question
     * @return Matching document chunks
     */
    @PostMapping("/search")
    public ResponseEntity<List<RetrievedDocumentResponse>> search(
            @Valid @RequestBody RagRequest request) {

        /*
         * Call the retrieval service.
         *
         * The service performs semantic search
         * using the VectorStore.
         */
        List<RetrievedDocumentResponse> documents =
                ragRetrievalService.searchDocuments(
                        request.getQuestion()
                );

        /*
         * Return the retrieved documents
         * as a JSON response.
         */
        return ResponseEntity.ok(documents);
    }
}
