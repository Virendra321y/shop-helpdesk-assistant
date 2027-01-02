package com.virendra.ai.chat.service;

import java.util.Set;

import com.virendra.ai.chat.dto.ComplaintAnalysisResponse;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
/*
 * LEVEL 3: Structured complaint analysis service.
 *
 * Gemini converts natural-language complaint text into
 * category, priority and summary fields. Java validates
 * the model-generated category/priority against allowlists.
 */
public class ComplaintAnalysisService {

    private static final Set<String> ALLOWED_CATEGORIES = Set.of(
            "RETURN", "ORDER_STATUS", "PRODUCT", "DELIVERY", "OTHER"
    );

    private static final Set<String> ALLOWED_PRIORITIES = Set.of(
            "LOW", "MEDIUM", "HIGH"
    );

    private static final String SYSTEM_PROMPT = """
            Analyze the customer complaint and return structured JSON.

            category must be one of:
            RETURN, ORDER_STATUS, PRODUCT, DELIVERY, OTHER

            priority must be one of:
            LOW, MEDIUM, HIGH

            summary must be short and must not invent facts.
            """;

    private final ChatClient.Builder chatClientBuilder;

    public ComplaintAnalysisService(ChatClient.Builder chatClientBuilder) {
        this.chatClientBuilder = chatClientBuilder;
    }

    /*
     * LEVEL 3: Structured output and Java validation.
     *
     * STEP 1: Ask Gemini to analyze complaint text.
     * STEP 2: Convert model JSON into ComplaintAnalysisResponse
     *         using .entity(...).
     * STEP 3: Reject null/blank required fields.
     * STEP 4: Normalize category/priority to uppercase.
     * STEP 5: Check values against Java allowlists.
     * STEP 6: Return a validated Java object.
     *
     * .entity(...) performs conversion, not safety validation.
     * Java allowlists remain the actual boundary.
     */
    public ComplaintAnalysisResponse analyze(String complaint) {
        ComplaintAnalysisResponse response = chatClientBuilder.build()
                .prompt()
                .system(SYSTEM_PROMPT)
                .user(complaint)
                .call()
                .entity(ComplaintAnalysisResponse.class);

        if (response == null
                || response.category() == null
                || response.priority() == null
                || response.summary() == null
                || response.summary().isBlank()) {
            throw new IllegalStateException(
                    "Gemini returned an incomplete complaint analysis"
            );
        }

        String category = response.category().trim().toUpperCase();
        String priority = response.priority().trim().toUpperCase();

        if (!ALLOWED_CATEGORIES.contains(category)) {
            throw new IllegalStateException(
                    "Gemini returned an unsupported complaint category"
            );
        }

        if (!ALLOWED_PRIORITIES.contains(priority)) {
            throw new IllegalStateException(
                    "Gemini returned an unsupported complaint priority"
            );
        }

        return new ComplaintAnalysisResponse(
                category,
                priority,
                response.summary().trim()
        );
    }
}
