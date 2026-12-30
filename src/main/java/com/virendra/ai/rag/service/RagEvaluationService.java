package com.virendra.ai.rag.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import com.virendra.ai.rag.dto.RagEvaluationRequest;
import com.virendra.ai.rag.dto.RagEvaluationResponse;
import com.virendra.ai.rag.dto.RagGenerationResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Service responsible for Level 5.5 RAG Evaluation.
 *
 * This service evaluates the answer generated
 * by our existing Level 5.4 RAG pipeline.
 *
 * Evaluation process:
 *
 * 1. Receive customer question.
 * 2. Generate actual answer using Gemini.
 * 3. Compare answer with expected keywords.
 * 4. Calculate keyword match percentage.
 * 5. Return evaluation results.
 *
 * This service does not modify the
 * existing RAG generation logic.
 */
@Service
public class RagEvaluationService {

    /**
     * Reuse Level 5.4 generation service.
     *
     * This service internally performs:
     *
     * Retrieval -> Context Augmentation
     * -> Gemini Chat Model -> Final Answer
     */
    @Autowired
    private RagGenerationService ragGenerationService;

    /**
     * Evaluates the Gemini-generated answer.
     *
     * @param request Contains question and expected keywords
     * @return Evaluation result
     */
    public RagEvaluationResponse evaluate(
            RagEvaluationRequest request) {

        /*
         * STEP 1: Generate the actual RAG answer.
         *
         * We reuse the existing Level 5.4 pipeline.
         */
        RagGenerationResponse generationResponse =
                ragGenerationService.generateAnswer(
                        request.question()
                );

        /*
         * STEP 2: Extract the AI-generated answer.
         *
         * Handle null safely.
         */
        String actualAnswer = generationResponse.answer();

        if (actualAnswer == null) {
            actualAnswer = "";
        }

        /*
         * STEP 3: Normalize answer for comparison.
         *
         * Lowercase conversion makes the comparison
         * case-insensitive.
         */
        String normalizedAnswer =
                actualAnswer.toLowerCase(Locale.ROOT);

        /*
         * STEP 4: Prepare result lists.
         *
         * matchedKeywords:
         * Keywords present in the answer.
         *
         * missingKeywords:
         * Keywords absent from the answer.
         */
        List<String> matchedKeywords = new ArrayList<>();
        List<String> missingKeywords = new ArrayList<>();

        /*
         * STEP 5: Compare expected keywords.
         *
         * This is a simple text matching approach.
         *
         * It does not understand semantic meaning.
         */
        for (String keyword : request.expectedKeywords()) {

            String normalizedKeyword =
                    keyword.toLowerCase(Locale.ROOT);

            if (normalizedAnswer.contains(normalizedKeyword)) {

                matchedKeywords.add(keyword);

            } else {

                missingKeywords.add(keyword);
            }
        }

        /*
         * STEP 6: Calculate evaluation score.
         *
         * Formula:
         *
         * Score = Matched Keywords / Total Keywords * 100
         */
        double score =
                (matchedKeywords.size() * 100.0)
                        / request.expectedKeywords().size();

        /*
         * STEP 7: Determine pass/fail.
         *
         * For this learning example,
         * all expected keywords must match.
         */
        boolean passed = missingKeywords.isEmpty();

        /*
         * STEP 8: Return evaluation result.
         */
        return new RagEvaluationResponse(
                request.question(),
                actualAnswer,
                request.expectedKeywords(),
                matchedKeywords,
                missingKeywords,
                score,
                passed
        );
    }
}
