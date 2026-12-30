package com.virendra.ai.security.service;

import java.util.Map;

import com.virendra.ai.security.dto.SecureOrderRequest;
import com.virendra.ai.security.dto.SecureOrderResponse;

import org.springframework.stereotype.Service;

/**
 * Level 8.4: Secure Order Service.
 *
 * Demonstrates authorization logic.
 *
 * Business rules:
 *
 * 1. Each order belongs to a customer.
 * 2. Customer may access only owned orders.
 * 3. Unauthorized requests return no order status.
 * 4. Unknown orders return a controlled response.
 *
 * Important:
 *
 * Customer identity is simulated.
 * Real authentication is not implemented.
 */
@Service
public class SecureOrderService {

    /**
     * Synthetic order ownership data.
     *
     * Key:
     * Order ID
     *
     * Value:
     * Customer ID
     */
    private static final Map<String, String> ORDER_OWNERS = Map.of(
            "12345", "C101",
            "12346", "C102",
            "12347", "C103"
    );

    /**
     * Synthetic order status data.
     */
    private static final Map<String, String> ORDER_STATUSES = Map.of(
            "12345", "SHIPPED",
            "12346", "PROCESSING",
            "12347", "DELIVERED"
    );

    /**
     * Checks order ownership before returning status.
     *
     * @param request Customer and order identifiers
     * @return Controlled authorization result
     */
    public SecureOrderResponse getOrderStatus(
            SecureOrderRequest request) {

        /*
         * STEP 1: Find order owner.
         *
         * No Gemini call is required.
         */
        String ownerId = ORDER_OWNERS.get(
                request.orderId()
        );

        /*
         * STEP 2: Handle unknown order.
         */
        if (ownerId == null) {

            return new SecureOrderResponse(
                    "NOT_FOUND",
                    "Order not found",
                    null
            );
        }

        /*
         * STEP 3: Verify order ownership.
         *
         * Only matching customer ID is allowed.
         */
        if (!ownerId.equals(request.customerId())) {

            return new SecureOrderResponse(
                    "FORBIDDEN",
                    "You are not authorized to access this order",
                    null
            );
        }

        /*
         * STEP 4: Return authorized order status.
         */
        String orderStatus = ORDER_STATUSES.get(
                request.orderId()
        );

        return new SecureOrderResponse(
                "SUCCESS",
                "Order status retrieved successfully",
                orderStatus
        );
    }
}
