package com.virendra.ai.agent.execution.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import com.virendra.ai.agent.execution.dto.AgentExecutionResponse;
import com.virendra.ai.agent.execution.dto.ExecutableTask;
import com.virendra.ai.agent.execution.dto.ExecutionPlan;
import com.virendra.ai.agent.execution.dto.TaskExecutionResult;

import com.virendra.ai.coordination.functions.ShopBusinessTools;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * LEVEL 7.4: Agent Plan Execution Service.
 *
 * This service demonstrates a bounded
 * plan-execution workflow.
 *
 * Process:
 *
 * 1. Ask Gemini to generate a structured plan.
 * 2. Validate allowed task types and parameters.
 * 3. Execute Java business methods.
 * 4. Collect execution results.
 * 5. Ask Gemini to summarize the results.
 *
 * Java controls actual tool execution.
 */
@Service
public class AgentExecutionService {

    /**
     * Gemini ChatClient.Builder.
     */
    @Autowired
    private ChatClient.Builder chatClientBuilder;

    /**
     * Reuse Level 6.5 business tools.
     *
     * These methods contain synthetic order
     * and inventory information.
     */
    @Autowired
    private ShopBusinessTools shopBusinessTools;

    /**
     * Maximum allowed tasks per request.
     *
     * This prevents excessively large plans.
     */
    private static final int MAX_TASKS = 3;

    /**
     * Allowed task types.
     *
     * Java enforces this allowlist.
     */
    private static final Set<String> ALLOWED_TASKS = Set.of(
            "ORDER_STATUS",
            "PRODUCT_AVAILABILITY"
    );

    /**
     * Gemini planning instructions.
     *
     * Gemini should produce structured tasks
     * with explicit IDs.
     */
    private static final String PLANNING_PROMPT = """
            You are a Shop Helpdesk Planning Assistant.

            Convert the customer request into executable tasks.

            Allowed task types:

            ORDER_STATUS
            PRODUCT_AVAILABILITY

            Rules:

            1. Generate only required tasks.
            2. Maximum three tasks.
            3. Do not invent order IDs.
            4. Do not invent product IDs.
            5. Use orderId for ORDER_STATUS.
            6. Use productId for PRODUCT_AVAILABILITY.
            7. Do not include refund or cancellation tasks.
            8. Return structured task objects.
            """;

    /**
     * Executes the complete plan-execution workflow.
     *
     * @param message Customer request
     * @return Execution results and final answer
     */
    public AgentExecutionResponse execute(String message) {

        /*
         * STEP 1: Create Gemini ChatClient.
         */
        ChatClient chatClient = chatClientBuilder.build();

        /*
         * STEP 2: Generate structured plan.
         *
         * Gemini proposes tasks.
         *
         * No Java business tool is executed yet.
         */
        ExecutionPlan executionPlan = chatClient.prompt()
                .system(PLANNING_PROMPT)
                .user(message)
                .call()
                .entity(ExecutionPlan.class);

        /*
         * STEP 3: Validate planning result.
         */
        if (executionPlan == null ||
                executionPlan.tasks() == null) {

            throw new IllegalStateException(
                    "Gemini returned an invalid execution plan"
            );
        }

        /*
         * STEP 4: Validate allowed tasks.
         *
         * Unsupported tasks are excluded.
         *
         * Limit execution to MAX_TASKS.
         */
        List<ExecutableTask> validatedTasks =
                executionPlan.tasks()
                        .stream()
                        .filter(task -> task != null)
                        .filter(task -> ALLOWED_TASKS.contains(
                                task.taskType()
                        ))
                        .limit(MAX_TASKS)
                        .toList();

        /*
         * STEP 5: Execute validated tasks.
         *
         * Java explicitly selects the method
         * based on taskType.
         *
         * Gemini does not directly execute tools.
         */
        List<TaskExecutionResult> results = new ArrayList<>();

        for (ExecutableTask task : validatedTasks) {

            String result;

            /*
             * Execute the corresponding Java method.
             *
             * This is deterministic routing.
             */
            switch (task.taskType()) {

                case "ORDER_STATUS" -> {

                    /*
                     * Validate order ID.
                     */
                    if (task.orderId() == null ||
                            !task.orderId().matches("[0-9]{5}")) {

                        result = "INVALID_ORDER_ID";

                    } else {

                        result = shopBusinessTools.getShopOrderStatus(
                                task.orderId()
                        );
                    }
                }

                case "PRODUCT_AVAILABILITY" -> {

                    /*
                     * Validate product ID.
                     */
                    if (task.productId() == null ||
                            !task.productId().matches("P[0-9]{3}")) {

                        result = "INVALID_PRODUCT_ID";

                    } else {

                        result = shopBusinessTools
                                .getShopProductAvailability(
                                        task.productId()
                                );
                    }
                }

                default -> result = "UNSUPPORTED_TASK";
            }

            /*
             * Record task execution result.
             */
            results.add(new TaskExecutionResult(
                    task.taskType(),
                    "COMPLETED",
                    result
            ));
        }

        /*
         * STEP 6: Generate final customer answer.
         *
         * Gemini receives the actual Java results.
         *
         * It must not invent missing information.
         */
        String finalAnswer = chatClient.prompt()
                .system("""
                        You are a Shop Helpdesk Assistant.

                        Rules:
                        1. Respond politely in simple Hindi.
                        2. Use only the provided task results.
                        3. Do not invent order or stock data.
                        4. Explain errors clearly.
                        5. Do not claim any data was modified.
                        """)
                .user("""
                        Customer request:
                        %s

                        Task results:
                        %s
                        """.formatted(message, results))
                .call()
                .content();

        /*
         * STEP 7: Return final workflow result.
         */
        return new AgentExecutionResponse(
                message,
                validatedTasks,
                results,
                finalAnswer,
                "COMPLETED"
        );
    }
}
