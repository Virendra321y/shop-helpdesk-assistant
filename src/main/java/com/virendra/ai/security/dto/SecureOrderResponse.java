package com.virendra.ai.security.dto;

/**
 * Level 8.4: Secure Order Response.
 *
 * Contains:
 *
 * status:
 * SUCCESS, FORBIDDEN, or NOT_FOUND.
 *
 * message:
 * Safe response message.
 *
 * orderStatus:
 * Actual order status when authorized.
 */
public record SecureOrderResponse(

        String status,

        String message,

        String orderStatus

) {
}
