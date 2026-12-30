package com.virendra.ai.agent.workflow.service;

import com.virendra.ai.agent.workflow.business.OrderLookupService;
import com.virendra.ai.agent.workflow.dto.WorkflowRequest;
import com.virendra.ai.agent.workflow.dto.WorkflowResponse;

import org.springframework.ai.chat.client.ChatClient;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * LEVEL 7.1: Java-Controlled Helpdesk Workflow.
 *
 * This service coordinates multiple business steps.
 *
 * Workflow:
 *
 * STEP 1: Receive validated customer request.
 * STEP 2: Check order status using Java service.
 * STEP 3: Summarize complaint using Gemini.
 * STEP 4: Generate customer response using Gemini.
 * STEP 5: Return workflow result.
 *
 * Important:
 *
 * Java decides the execution sequence.
 * Gemini does not select workflow steps.
 *
 * This is a deterministic workflow,
 * not an autonomous AI agent.
 */
@Service
public class HelpdeskWorkflowService {

    /**
     * Inject normal Java business service.
     */
    @Autowired
    private OrderLookupService orderLookupService;

    /**
     * Inject Gemini ChatClient.Builder.
     */
    @Autowired
    private ChatClient.Builder chatClientBuilder;

    /**
     * Executes the helpdesk workflow.
     *
     * @param request Customer order and complaint
     * @return Workflow result
     */
    public WorkflowResponse executeWorkflow(
            WorkflowRequest request) {

        /*
         * STEP 1: Check order status.
         *
         * This is normal Java business logic.
         *
         * No Gemini call happens here.
         */
        String orderStatus =
                orderLookupService.getOrderStatus(
                        request.orderId()
                );

        /*
         * STEP 2: Handle unknown order.
         *
         * Do not ask Gemini to invent
         * an order status.
         */
        if ("NOT_FOUND".equals(orderStatus)) {

            return new WorkflowResponse(
                    request.orderId(),
                    "NOT_FOUND",
                    "",
                    "Maaf kijiye, order nahi mila.",
                    "FAILED"
            );
        }

        /*
         * STEP 3: Build Gemini ChatClient.
         *
         * This client is configured using
         * application.properties.
         */
        ChatClient chatClient = chatClientBuilder.build();

        /*
         * STEP 4: Summarize customer complaint.
         *
         * Gemini is used only for
         * natural-language understanding.
         */
        String complaintSummary = chatClient.prompt()
                .system("""
                        You summarize customer complaints.

                        Rules:
                        1. Keep summary short.
                        2. Do not invent facts.
                        3. Respond in simple English.
                        """)
                .user(request.complaint())
                .call()
                .content();

        /*
         * STEP 5: Generate final customer response.
         *
         * Gemini receives:
         *
         * - Actual order status from Java
         * - Complaint summary
         *
         * Gemini should not invent
         * delivery dates or refunds.
         */
        String finalAnswer = chatClient.prompt()
                .system("""
                        You are a Shop Helpdesk Assistant.

                        Rules:
                        1. Respond politely in simple Hindi.
                        2. Use the provided order status.
                        3. Do not invent delivery dates.
                        4. Do not promise refunds.
                        5. Explain the next safe step.
                        """)
                .user("""
                        Order ID: %s

                        Order Status: %s

                        Complaint Summary: %s
                        """.formatted(
                        request.orderId(),
                        orderStatus,
                        complaintSummary
                ))
                .call()
                .content();

        /*
         * STEP 6: Return workflow result.
         *
         * Workflow status is COMPLETED
         * after both Gemini calls succeed.
         */
        return new WorkflowResponse(
                request.orderId(),
                orderStatus,
                complaintSummary,
                finalAnswer,
                "COMPLETED"
        );
    }
}
