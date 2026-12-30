package com.virendra.ai.evaluation.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import com.virendra.ai.evaluation.dto.AnswerEvaluationRequest;
import com.virendra.ai.evaluation.dto.AnswerEvaluationResponse;

import org.springframework.stereotype.Service;

/**
 * Level 8.1: Answer Evaluation Service.
 *
 * This service evaluates an AI-generated answer
 * using expected keywords.
 *
 * Business process:
 *
 * 1. Receive expected keywords.
 * 2. Normalize the actual answer.
 * 3. Compare expected keywords.
 * 4. Calculate match percentage.
 * 5. Return pass/fail result.
 *
 * No Gemini API call is performed.
 */
@Service
public class AnswerEvaluationService {

    /**
     * Evaluates an AI-generated answer.
     *
     * @param request Evaluation input
     * @return Evaluation result
     */
    public AnswerEvaluationResponse evaluate(
            AnswerEvaluationRequest request) {

        /*
         * STEP 1: Normalize the answer.
         *
         * Lowercase conversion allows
         * case-insensitive comparison.
         */
        String normalizedAnswer =
                request.actualAnswer().toLowerCase(Locale.ROOT);

        /*
         * STEP 2: Prepare result lists.
         */
        List<String> matchedKeywords = new ArrayList<>();
        List<String> missingKeywords = new ArrayList<>();

        /*
         * STEP 3: Compare expected keywords.
         *
         * Each keyword is checked against
         * the actual answer.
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
         * STEP 4: Calculate keyword match score.
         *
         * Formula:
         *
         * Score = Matched / Total * 100
         */
        double score =
                (matchedKeywords.size() * 100.0)
                        / request.expectedKeywords().size();

        /*
         * STEP 5: Determine pass/fail.
         *
         * All expected keywords must match.
         */
        boolean passed = missingKeywords.isEmpty();

        /*
         * STEP 6: Return evaluation result.
         */
        return new AnswerEvaluationResponse(
                score,
                passed,
                matchedKeywords,
                missingKeywords
        );
    }
}
