package com.virendra.ai.agent.planning.dto;

import java.util.List;

/**
 * Response DTO for Level 7.3.
 *
 * Contains the tasks suggested by Gemini.
 *
 * This is a planning result only.
 *
 * No Java tools are executed.
 */
public record PlanningResponse(

        List<PlannedTask> tasks

) {
}
