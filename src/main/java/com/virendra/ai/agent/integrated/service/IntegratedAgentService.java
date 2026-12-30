package com.virendra.ai.agent.integrated.service;

import java.util.ArrayList;
import java.util.List;

import com.virendra.ai.agent.execution.dto.AgentExecutionResponse;
import com.virendra.ai.agent.execution.service.AgentExecutionService;

import com.virendra.ai.agent.planning.dto.PlannedTask;
import com.virendra.ai.agent.planning.dto.PlanningResponse;
import com.virendra.ai.agent.planning.service.PlanningService;

import com.virendra.ai.agent.integrated.dto.IntegratedAgentResponse;

import com.virendra.ai.rag.dto.OptimizedRagResponse;
import com.virendra.ai.rag.service.OptimizedRagService;

import org.springframework.ai.chat.client.ChatClient;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Level 7.8: Integrated Agent Service.
 *
 * Responsibilities:
 *
 * 1. Analyze customer request using AI Planning.
 * 2. Execute supported order/product operations.
 * 3. Retrieve shop policy information using RAG.
 * 4. Combine results.
 * 5. Generate final customer response.
 *
 * Java controls actual execution.
 */
@Service
public class IntegratedAgentService {

    /**
     * Gemini planning service from Level 7.3.
     */
    @Autowired
    private PlanningService planningService;

    /**
     * Order/product execution service from Level 7.4.
     */
    @Autowired
    private AgentExecutionService agentExecutionService;

    /**
     * RAG service from Level 5.6.
     */
    @Autowired
    private OptimizedRagService optimizedRagService;

    /**
     * Gemini ChatClient.Builder.
     */
    @Autowired
    private ChatClient.Builder chatClientBuilder;

    /**
     * Executes the integrated helpdesk workflow.
     *
     * @param message Customer request
     * @return Combined workflow response
     */
    public IntegratedAgentResponse process(String message) {

        /*
         * STEP 1: Generate task plan.
         *
         * Gemini identifies required task types.
         *
         * Example:
         * ORDER_STATUS
         * PRODUCT_AVAILABILITY
         * RETURN_POLICY
         */
        PlanningResponse plan = planningService.createPlan(message);

        /*
         * STEP 2: Initialize execution results.
         */
        List<String> executedTasks = new ArrayList<>();
        List<String> businessResults = new ArrayList<>();

        /*
         * STEP 3: Identify required capabilities.
         *
         * We use the validated task types
         * returned by PlanningService.
         */
        boolean requiresOrderOrProduct = false;
        boolean requiresReturnPolicy = false;

        for (PlannedTask task : plan.tasks()) {

            if ("ORDER_STATUS".equals(task.taskType()) ||
                    "PRODUCT_AVAILABILITY".equals(task.taskType())) {

                requiresOrderOrProduct = true;
            }

            if ("RETURN_POLICY".equals(task.taskType())) {

                requiresReturnPolicy = true;
            }
        }

        /*
         * STEP 4: Execute order/product operations.
         *
         * AgentExecutionService internally:
         *
         * 1. Generates its own structured plan.
         * 2. Validates tasks.
         * 3. Executes Java business methods.
         * 4. Generates an intermediate Gemini answer.
         *
         * This is a learning-level reuse strategy.
         */
        if (requiresOrderOrProduct) {

            AgentExecutionResponse executionResponse =
                    agentExecutionService.execute(message);

            executedTasks.add("ORDER_PRODUCT_EXECUTION");

            businessResults.add(
                    "Order/Product Result: "
                            + executionResponse.finalAnswer()
            );
        }

        /*
         * STEP 5: Execute RAG for return policy.
         *
         * OptimizedRagService:
         *
         * 1. Retrieves relevant policy documents.
         * 2. Applies similarity threshold.
         * 3. Calls Gemini for document-based answer.
         */
        if (requiresReturnPolicy) {

            OptimizedRagResponse ragResponse =
                    optimizedRagService.generateOptimizedAnswer(
                            "What is the shop return policy?"
                    );

            executedTasks.add("RETURN_POLICY_RAG");

            businessResults.add(
                    "Return Policy Result: "
                            + ragResponse.answer()
            );
        }

        /*
         * STEP 6: Handle unsupported requests.
         *
         * No tools should execute if no
         * supported task was identified.
         */
        if (executedTasks.isEmpty()) {

            return new IntegratedAgentResponse(
                    message,
                    executedTasks,
                    "Maaf kijiye, is request ke liye "
                            + "supported functionality available nahi hai.",
                    "REJECTED"
            );
        }

        /*
         * STEP 7: Prepare final Gemini prompt.
         *
         * Gemini receives results from
         * the executed business operations.
         */
        String userPrompt = """
                Customer Request:
                %s

                Verified Business Results:
                %s
                """.formatted(
                message,
                String.join("\n", businessResults)
        );

        /*
         * STEP 8: Generate final combined response.
         *
         * Gemini should summarize only the
         * supplied business results.
         */
        String finalAnswer = chatClientBuilder.build()
                .prompt()
                .system("""
                        You are a Shop Helpdesk Assistant.

                        Rules:
                        1. Respond politely in simple Hindi.
                        2. Use only the provided business results.
                        3. Do not invent order or policy information.
                        4. Do not promise refunds or cancellations.
                        5. Keep the answer clear and concise.
                        """)
                .user(userPrompt)
                .call()
                .content();

        /*
         * STEP 9: Return integrated workflow result.
         */
        return new IntegratedAgentResponse(
                message,
                executedTasks,
                finalAnswer,
                "COMPLETED"
        );
    }
}
