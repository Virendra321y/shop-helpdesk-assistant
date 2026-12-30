package com.virendra.ai.agent.approval.dto;

/**
 * Response DTO for approval workflow.
 *
 * approvalId:
 * Unique approval request identifier.
 *
 * orderId:
 * Customer order identifier.
 *
 * status:
 * Current approval workflow status.
 *
 * message:
 * Human-readable result.
 */
public record ApprovalResponse(

        String approvalId,

        String orderId,

        String status,

        String message

) {
}
