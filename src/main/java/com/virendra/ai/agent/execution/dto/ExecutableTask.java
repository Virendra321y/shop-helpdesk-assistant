package com.virendra.ai.agent.execution.dto;

/**
 * Represents one executable task.
 *
 * Fields:
 *
 * taskType:
 * Allowed business operation.
 *
 * orderId:
 * Required for ORDER_STATUS.
 *
 * productId:
 * Required for PRODUCT_AVAILABILITY.
 *
 * description:
 * Human-readable task description.
 *
 * Important:
 *
 * IDs are stored in dedicated fields.
 * We do not parse IDs from free-text descriptions.
 */
public record ExecutableTask(

        String taskType,

        String orderId,

        String productId,

        String description

) {
}
