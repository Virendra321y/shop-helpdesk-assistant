package com.virendra.ai.tools.service;

import com.virendra.ai.tools.functions.OrderStatusTool;

import org.springframework.ai.chat.client.ChatClient;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Service responsible for Tool Calling.
 *
 * This service:
 *
 * 1. Receives the customer question.
 * 2. Registers the available Java tool.
 * 3. Sends the question to Gemini.
 * 4. Allows Spring AI to execute the tool
 *    if Gemini requests it.
 * 5. Returns the final Gemini-generated answer.
 */
@Service
public class ToolChatService {

    /**
     * Spring AI ChatClient.Builder.
     *
     * Configured automatically using the
     * Google Gemini Chat Model.
     */
    @Autowired
    private ChatClient.Builder chatClientBuilder;

    /**
     * Inject our OrderStatusTool Spring bean.
     *
     * The tool contains the read-only
     * getOrderStatus method.
     */
    @Autowired
    private OrderStatusTool orderStatusTool;

    /**
     * System instructions for Gemini.
     *
     * These instructions help Gemini understand
     * when to use the registered tool.
     */
    private static final String SYSTEM_PROMPT = """
            You are a Shop Helpdesk Assistant.

            Rules:

            1. Answer customers politely in simple Hindi.

            2. When a customer asks about an order status,
               use the available getOrderStatus tool.

            3. Never invent order status information.

            4. If an order is not found, clearly say so.

            5. Do not claim that an order has been updated,
               cancelled, or refunded.
            """;

    /**
     * Processes a customer question using Gemini
     * and the registered Java tool.
     *
     * Internal process:
     *
     * STEP 1:
     * Build the ChatClient.
     *
     * STEP 2:
     * Send system instructions and user question.
     *
     * STEP 3:
     * Register OrderStatusTool with the request.
     *
     * STEP 4:
     * Gemini may request getOrderStatus().
     *
     * STEP 5:
     * Spring AI executes the Java method
     * and sends its result back to Gemini.
     *
     * STEP 6:
     * Gemini generates the final answer.
     *
     * @param message Customer question
     * @return Final Gemini-generated answer
     */
    public String chatWithTools(String message) {

        /*
         * Create ChatClient using configured
         * Gemini Chat Model.
         */
        ChatClient chatClient = chatClientBuilder.build();

        /*
         * Execute a tool-enabled AI request.
         *
         * .system():
         * Defines assistant instructions.
         *
         * .user():
         * Contains the customer's question.
         *
         * .tools():
         * Registers the Java tool for this request.
         *
         * .call():
         * Sends request to Gemini and handles
         * the tool-calling loop.
         *
         * .content():
         * Returns the final generated text.
         */
        return chatClient.prompt()
                .system(SYSTEM_PROMPT)
                .user(message)
                .tools(orderStatusTool)
                .call()
                .content();
    }
}
