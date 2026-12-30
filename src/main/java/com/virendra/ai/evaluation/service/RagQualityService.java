package com.virendra.ai.evaluation.service;

import java.util.List;
import java.util.Locale;

import com.virendra.ai.evaluation.dto.AnswerEvaluationRequest;
import com.virendra.ai.evaluation.dto.AnswerEvaluationResponse;
import com.virendra.ai.evaluation.dto.RagQualityRequest;
import com.virendra.ai.evaluation.dto.RagQualityResponse;

import com.virendra.ai.rag.dto.RetrievedDocumentResponse;
import com.virendra.ai.rag.dto.RagGenerationResponse;

import com.virendra.ai.rag.service.RagRetrievalService;
import com.virendra.ai.rag.service.RagGenerationService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Level 8.2: RAG Quality Evaluation Service.
 *
 * Responsibilities:
 *
 * 1. Retrieve documents for the customer question.
 * 2. Check expected source document.
 * 3. Generate RAG answer using Gemini.
 * 4. Evaluate expected keywords.
 * 5. Return combined evaluation result.
 *
 * Existing RAG and answer evaluation services
 * are reused without modification.
 */
@Service
public class RagQualityService {

    /**
     * Reuse Level 5.2 retrieval service.
     */
    @Autowired
    private RagRetrievalService ragRetrievalService;

    /**
     * Reuse Level 5.4 generation service.
     */
    @Autowired
    private RagGenerationService ragGenerationService;

    /**
     * Reuse Level 8.1 answer evaluation service.
     */
    @Autowired
    private AnswerEvaluationService answerEvaluationService;

    /**
     * Evaluates RAG retrieval and answer quality.
     *
     * @param request Evaluation expectations
     * @return Combined quality result
     */
    public RagQualityResponse evaluate(RagQualityRequest request) {

        /*
         * STEP 1: Retrieve relevant documents.
         *
         * VectorStore performs semantic search.
         */
        List<RetrievedDocumentResponse> documents =
                ragRetrievalService.searchDocuments(
                        request.question()
                );

        /*
         * STEP 2: Extract retrieved source names.
         *
         * Remove duplicate source names.
         */
        List<String> retrievedSources = documents.stream()
                .map(RetrievedDocumentResponse::source)
                .distinct()
                .toList();

        /*
         * STEP 3: Check expected source.
         *
         * This is an exact source-name comparison.
         */
        boolean sourceMatched = retrievedSources.stream()
                .anyMatch(source ->
                        source.equalsIgnoreCase(
                                request.expectedSource()
                        )
                );

        /*
         * STEP 4: Generate RAG answer.
         *
         * This calls Gemini Chat Model.
         *
         * Note:
         * RagGenerationService internally performs
         * retrieval again through RagContextService.
         */
        RagGenerationResponse generationResponse =
                ragGenerationService.generateAnswer(
                        request.question()
                );

        /*
         * STEP 5: Prepare answer evaluation input.
         */
        AnswerEvaluationRequest answerRequest =
                new AnswerEvaluationRequest(
                        request.question(),
                        generationResponse.answer(),
                        request.expectedKeywords()
                );

        /*
         * STEP 6: Evaluate generated answer.
         *
         * Keyword matching is performed in Java.
         */
        AnswerEvaluationResponse answerResult =
                answerEvaluationService.evaluate(
                        answerRequest
                );

        /*
         * STEP 7: Calculate overall result.
         *
         * Both checks must pass.
         */
        boolean overallPassed =
                sourceMatched && answerResult.passed();

        /*
         * STEP 8: Return evaluation response.
         */
        return new RagQualityResponse(
                request.question(),
                retrievedSources,
                sourceMatched,
                generationResponse.answer(),
                answerResult.score(),
                answerResult.passed(),
                overallPassed
        );
    }
}
