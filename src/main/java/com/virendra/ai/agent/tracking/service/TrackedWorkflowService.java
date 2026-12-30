package com.virendra.ai.agent.tracking.service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import com.virendra.ai.agent.workflow.business.OrderLookupService;
import com.virendra.ai.agent.workflow.dto.WorkflowRequest;
import com.virendra.ai.agent.tracking.dto.WorkflowStep;
import com.virendra.ai.agent.tracking.dto.TrackedWorkflowResponse;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * LEVEL 7.2: Tracked Multi-Step Workflow Service.
 *
 * This service executes a fixed workflow and records
 * the execution status of each individual step.
 *
 * Workflow steps:
 *
 * 1. Retrieve order status using Java business logic.
 * 2. Summarize the customer complaint using Gemini.
 * 3. Generate a customer-friendly response using Gemini.
 *
 * Java controls the execution sequence.
 * Gemini is used only for language processing.
 */
@Service
public class TrackedWorkflowService {

    /**
     * Reuse the existing Level 7.1 order lookup service.
     *
     * This service retrieves order information
     * without calling the Gemini model.
     */
    @Autowired
    private OrderLookupService orderLookupService;

    /**
     * Spring AI ChatClient.Builder.
     *
     * Spring Boot configures this builder using
     * the Google Gemini Chat Model.
     */
    @Autowired
    private ChatClient.Builder chatClientBuilder;

    /**
     * Executes the complete tracked workflow.
     *
     * @param request Customer order ID and complaint
     * @return Workflow response with step execution details
     */
    public TrackedWorkflowResponse executeWorkflow(
            WorkflowRequest request) {

        /*
         * Generate a unique identifier for this execution.
         *
         * Each request receives a different workflow ID.
         */
        String workflowId = UUID.randomUUID().toString();

        /*
         * Maintain the execution status of workflow steps.
         */
        List<WorkflowStep> steps = new ArrayList<>();

        /*
         * Initialize workflow result variables.
         */
        String orderStatus = "";
        String complaintSummary = "";
        String finalAnswer = "";

        /*
         * STEP 1: ORDER LOOKUP
         *
         * This step uses normal Java business logic.
         *
         * No Gemini API call is required.
         */
        try {

            orderStatus = orderLookupService.getOrderStatus(
                    request.orderId()
            );

            /*
             * Stop the workflow if the order does not exist.
             */
            if ("NOT_FOUND".equals(orderStatus)) {

                steps.add(new WorkflowStep(
                        "ORDER_LOOKUP",
                        "FAILED",
                        "Order not found"
                ));

                steps.add(new WorkflowStep(
                        "COMPLAINT_SUMMARY",
                        "SKIPPED",
                        "Order lookup failed"
                ));

                steps.add(new WorkflowStep(
                        "RESPONSE_GENERATION",
                        "SKIPPED",
                        "Order lookup failed"
                ));

                return new TrackedWorkflowResponse(
                        workflowId,
                        request.orderId(),
                        orderStatus,
                        complaintSummary,
                        "Order not found",
                        "FAILED",
                        steps
                );
            }

            /*
             * Order lookup completed successfully.
             */
            steps.add(new WorkflowStep(
                    "ORDER_LOOKUP",
                    "COMPLETED",
                    "Order status retrieved successfully"
            ));

        } catch (Exception exception) {

            /*
             * Handle unexpected order lookup failures.
             *
             * Internal exception details are not
             * exposed in the API response.
             */
            steps.add(new WorkflowStep(
                    "ORDER_LOOKUP",
                    "FAILED",
                    "Order lookup failed"
            ));

            steps.add(new WorkflowStep(
                    "COMPLAINT_SUMMARY",
                    "SKIPPED",
                    "Previous step failed"
            ));

            steps.add(new WorkflowStep(
                    "RESPONSE_GENERATION",
                    "SKIPPED",
                    "Previous step failed"
            ));

            return new TrackedWorkflowResponse(
                    workflowId,
                    request.orderId(),
                    "",
                    "",
                    "Unable to process order request",
                    "FAILED",
                    steps
            );
        }

        /*
         * STEP 2: COMPLAINT SUMMARIZATION
         *
         * This is the first Gemini Chat Model call.
         *
         * Gemini receives the customer complaint
         * and generates a short summary.
         */
        try {

            ChatClient chatClient = chatClientBuilder.build();

            complaintSummary = chatClient.prompt()
                    .system("""
                            You are a customer complaint summarizer.

                            Rules:
                            1. Keep the summary short.
                            2. Do not invent facts.
                            3. Respond in simple English.
                            """)
                    .user(request.complaint())
                    .call()
                    .content();

            /*
             * Complaint summarization completed.
             */
            steps.add(new WorkflowStep(
                    "COMPLAINT_SUMMARY",
                    "COMPLETED",
                    "Complaint summarized successfully"
            ));

        } catch (Exception exception) {

            /*
             * Handle Gemini summarization failure.
             *
             * Do not execute final response generation.
             */
            steps.add(new WorkflowStep(
                    "COMPLAINT_SUMMARY",
                    "FAILED",
                    "Complaint summarization failed"
            ));

            steps.add(new WorkflowStep(
                    "RESPONSE_GENERATION",
                    "SKIPPED",
                    "Previous step failed"
            ));

            return new TrackedWorkflowResponse(
                    workflowId,
                    request.orderId(),
                    orderStatus,
                    "",
                    "Unable to summarize complaint",
                    "FAILED",
                    steps
            );
        }

        /*
         * STEP 3: FINAL RESPONSE GENERATION
         *
         * This is the second Gemini Chat Model call.
         *
         * Gemini receives:
         *
         * 1. Order ID
         * 2. Actual order status
         * 3. Complaint summary
         *
         * Gemini generates a customer-friendly answer.
         */
        try {

            ChatClient chatClient = chatClientBuilder.build();

            String userPrompt = """
                    Order ID: %s

                    Order Status: %s

                    Complaint Summary: %s
                    """.formatted(
                    request.orderId(),
                    orderStatus,
                    complaintSummary
            );

            finalAnswer = chatClient.prompt()
                    .system("""
                            You are a Shop Helpdesk Assistant.

                            Rules:
                            1. Respond politely in simple Hindi.
                            2. Use the provided order status.
                            3. Do not invent delivery dates.
                            4. Do not promise refunds.
                            5. Explain the next safe step.
                            """)
                    .user(userPrompt)
                    .call()
                    .content();

            /*
             * Final response generated successfully.
             */
            steps.add(new WorkflowStep(
                    "RESPONSE_GENERATION",
                    "COMPLETED",
                    "Customer response generated successfully"
            ));

        } catch (Exception exception) {

            /*
             * Handle Gemini response generation failure.
             */
            steps.add(new WorkflowStep(
                    "RESPONSE_GENERATION",
                    "FAILED",
                    "Response generation failed"
            ));

            return new TrackedWorkflowResponse(
                    workflowId,
                    request.orderId(),
                    orderStatus,
                    complaintSummary,
                    "Unable to generate customer response",
                    "FAILED",
                    steps
            );
        }

        /*
         * All workflow steps completed successfully.
         */
        return new TrackedWorkflowResponse(
                workflowId,
                request.orderId(),
                orderStatus,
                complaintSummary,
                finalAnswer,
                "COMPLETED",
                steps
        );
    }
}
