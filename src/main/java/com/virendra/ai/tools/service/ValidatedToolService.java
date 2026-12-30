package com.virendra.ai.tools.service;

import com.virendra.ai.tools.functions.ValidatedOrderStatusTool;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Level 6.2 Tool Calling Service.
 *
 * Responsibilities:
 *
 * 1. Receive customer question.
 * 2. Register validated order status tool.
 * 3. Send question to Gemini.
 * 4. Allow Spring AI to execute the tool.
 * 5. Return final Gemini response.
 */
@Service
public class ValidatedToolService {

    /**
     * Gemini ChatClient.Builder.
     */
    @Autowired
    private ChatClient.Builder chatClientBuilder;

    /**
     * Inject validated order status tool.
     */
    @Autowired
    private ValidatedOrderStatusTool validatedOrderStatusTool;

    /**
     * Instructions for Gemini.
     *
     * Important:
     *
     * Tool validation is enforced in Java.
     * These instructions only guide the model.
     */
    private static final String SYSTEM_PROMPT = """
            You are a Shop Helpdesk Assistant.

            Rules:

            1. Answer politely in simple Hindi.

            2. Use getValidatedOrderStatus when a customer
               asks about an order status.

            3. Ask for the order ID if it is missing.

            4. Never invent an order ID or order status.

            5. If the tool returns INVALID_ORDER_ID,
               explain the required format.

            6. If the tool returns ORDER_NOT_FOUND,
               tell the customer the order was not found.

            7. Do not claim that orders have been
               cancelled, updated, or refunded.
            """;

    /**
     * Processes a customer question using
     * the validated Java tool.
     *
     * @param message Customer question
     * @return Gemini-generated response
     */
    public String chat(String message) {

        /*
         * Build ChatClient using Gemini model.
         */
        ChatClient chatClient = chatClientBuilder.build();

        /*
         * Register only the validated tool.
         *
         * Existing Level 6.1 tool remains unchanged,
         * but is not registered for this endpoint.
         */
        return chatClient.prompt()
                .system(SYSTEM_PROMPT)
                .user(message)
                .tools(validatedOrderStatusTool)
                .call()
                .content();
    }
}
