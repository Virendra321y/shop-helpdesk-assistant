package com.virendra.ai.agent.planning.service;

import java.util.List;
import java.util.Set;

import com.virendra.ai.agent.planning.dto.PlannedTask;
import com.virendra.ai.agent.planning.dto.PlanningResponse;

import org.springframework.ai.chat.client.ChatClient;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * LEVEL 7.3: AI Planning Service.
 *
 * Responsibilities:
 *
 * 1. Receive complex customer request.
 * 2. Ask Gemini to decompose it into tasks.
 * 3. Convert AI output into Java objects.
 * 4. Validate generated task types.
 * 5. Return a safe planning result.
 *
 * No tools are executed in this level.
 */
@Service
public class PlanningService {

    /**
     * Gemini ChatClient.Builder.
     */
    @Autowired
    private ChatClient.Builder chatClientBuilder;

    /**
     * Allowed task types.
     *
     * Java controls which operations
     * can appear in an accepted plan.
     */
    private static final Set<String> ALLOWED_TASKS = Set.of(
            "ORDER_STATUS",
            "PRODUCT_AVAILABILITY",
            "RETURN_POLICY"
    );

    /**
     * System instructions for Gemini.
     *
     * Gemini should only suggest supported tasks.
     */
    private static final String SYSTEM_PROMPT = """
            You are a Shop Helpdesk Planning Assistant.

            Analyze the customer's request.

            Break the request into smaller tasks.

            Allowed task types:

            ORDER_STATUS
            PRODUCT_AVAILABILITY
            RETURN_POLICY

            Rules:

            1. Generate only tasks required by the request.

            2. Use only the allowed task types.

            3. Do not invent order IDs or product IDs.

            4. Do not execute any tools.

            5. Do not include refund, cancellation,
               payment, or order modification tasks.

            6. Keep task descriptions short.

            7. Return a structured task list.
            """;

    /**
     * Generates and validates a task plan.
     *
     * @param message Customer request
     * @return Validated task plan
     */
    public PlanningResponse createPlan(String message) {

        /*
         * STEP 1: Build Gemini ChatClient.
         */
        ChatClient chatClient = chatClientBuilder.build();

        /*
         * STEP 2: Ask Gemini to generate
         * structured Java output.
         *
         * .entity():
         * Converts model output into PlanningResponse.
         *
         * This is similar to Level 3
         * structured output.
         */
        PlanningResponse plan = chatClient.prompt()
                .system(SYSTEM_PROMPT)
                .user(message)
                .call()
                .entity(PlanningResponse.class);

        /*
         * STEP 3: Handle empty planning result.
         */
        if (plan == null || plan.tasks() == null) {

            throw new IllegalStateException(
                    "Gemini returned an empty plan"
            );
        }

        /*
         * STEP 4: Validate generated tasks.
         *
         * Model output must not be trusted blindly.
         */
        List<PlannedTask> validatedTasks = plan.tasks()
                .stream()
                .filter(task -> task != null)
                .filter(task -> ALLOWED_TASKS.contains(
                        task.taskType()
                ))
                .toList();

        /*
         * STEP 5: Return validated plan.
         *
         * No Java tools are executed.
         */
        return new PlanningResponse(validatedTasks);
    }
}
