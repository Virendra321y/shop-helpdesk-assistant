package com.virendra.ai.tools.service;

import com.virendra.ai.tools.functions.ValidatedOrderStatusTool;
import com.virendra.ai.tools.functions.ProductAvailabilityTool;
import com.virendra.ai.tools.functions.ShopOpeningHoursTool;

import org.springframework.ai.chat.client.ChatClient;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Level 6.3: Dynamic Tool Selection Service.
 *
 * This service registers multiple Java tools
 * with the Gemini Chat Model.
 *
 * Available tools:
 *
 * 1. getValidatedOrderStatus
 * 2. checkProductAvailability
 * 3. getShopOpeningHours
 *
 * Gemini selects the appropriate tool
 * based on the customer's question.
 */
@Service
public class DynamicToolService {

    /**
     * Gemini ChatClient.Builder.
     */
    @Autowired
    private ChatClient.Builder chatClientBuilder;

    /**
     * Tool for order status.
     */
    @Autowired
    private ValidatedOrderStatusTool validatedOrderStatusTool;

    /**
     * Tool for product availability.
     */
    @Autowired
    private ProductAvailabilityTool productAvailabilityTool;

    /**
     * Tool for shop opening hours.
     */
    @Autowired
    private ShopOpeningHoursTool shopOpeningHoursTool;

    /**
     * Instructions for Gemini.
     *
     * These instructions help the model
     * select the correct tool.
     */
    private static final String SYSTEM_PROMPT = """
            You are a Shop Helpdesk Assistant.

            Available capabilities:

            1. Order status checking.
            2. Product availability checking.
            3. Shop opening hours.

            Rules:

            1. Answer politely in simple Hindi.

            2. Use the appropriate tool when the customer
               asks about an available capability.

            3. Do not invent order status,
               product stock, or opening hours.

            4. Ask for the required ID if it is missing.

            5. Do not claim that orders or products
               have been modified.
            """;

    /**
     * Processes a customer question using
     * dynamic tool selection.
     *
     * Internal process:
     *
     * STEP 1:
     * Build ChatClient.
     *
     * STEP 2:
     * Register all available tools.
     *
     * STEP 3:
     * Send customer question to Gemini.
     *
     * STEP 4:
     * Gemini decides which tool to request.
     *
     * STEP 5:
     * Spring AI executes the selected tool.
     *
     * STEP 6:
     * Gemini generates final answer.
     *
     * @param message Customer question
     * @return Gemini-generated answer
     */
    public String chat(String message) {

        /*
         * Build ChatClient.
         */
        ChatClient chatClient = chatClientBuilder.build();

        /*
         * Register multiple tools.
         *
         * Gemini can select one or more tools
         * depending on the customer question.
         */
        return chatClient.prompt()
                .system(SYSTEM_PROMPT)
                .user(message)
                .tools(
                        validatedOrderStatusTool,
                        productAvailabilityTool,
                        shopOpeningHoursTool
                )
                .call()
                .content();
    }
}
