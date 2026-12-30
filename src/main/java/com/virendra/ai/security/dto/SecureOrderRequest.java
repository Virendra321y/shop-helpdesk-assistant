package com.virendra.ai.security.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

/**
 * Level 8.4: Secure Order Request.
 *
 * customerId:
 * Simulated customer identity.
 *
 * orderId:
 * Requested order identifier.
 *
 * Important:
 * customerId is not authenticated.
 * This DTO is for local learning only.
 */
public record SecureOrderRequest(

        @NotBlank(message = "Customer ID is required")
        @Pattern(
                regexp = "C[0-9]{3}",
                message = "Customer ID must match C101 format"
        )
        String customerId,

        @NotBlank(message = "Order ID is required")
        @Pattern(
                regexp = "[0-9]{5}",
                message = "Order ID must contain five digits"
        )
        String orderId

) {
}
