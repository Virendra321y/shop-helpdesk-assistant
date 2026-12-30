package com.virendra.ai.agent.integrated.dto;

import java.util.List;

/**
 * Level 7.8: Integrated Agent Response.
 *
 * Contains:
 *
 * originalMessage:
 * Customer's original request.
 *
 * executedTasks:
 * List of operations performed.
 *
 * finalAnswer:
 * Gemini-generated combined response.
 *
 * status:
 * Overall workflow status.
 */
public record IntegratedAgentResponse(

        String originalMessage,

        List<String> executedTasks,

        String finalAnswer,

        String status

) {
}
