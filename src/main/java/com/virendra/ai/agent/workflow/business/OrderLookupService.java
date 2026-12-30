package com.virendra.ai.agent.workflow.business;

import java.util.Map;

import org.springframework.stereotype.Service;

/**
 * Level 7.1: Order Lookup Business Service.
 *
 * This class represents normal Java business logic.
 *
 * It does not use Gemini.
 *
 * Responsibilities:
 *
 * 1. Receive order ID.
 * 2. Search order records.
 * 3. Return order status.
 *
 * This example uses synthetic order data.
 */
@Service
public class OrderLookupService {

    /**
     * Synthetic order records.
     *
     * In production, these values would come
     * from an authorized Order Management Service.
     */
    private static final Map<String, String> ORDERS = Map.of(
            "12345", "SHIPPED",
            "12346", "PROCESSING",
            "12347", "DELIVERED"
    );

    /**
     * Retrieves order status.
     *
     * @param orderId Customer order identifier
     * @return Order status or NOT_FOUND
     */
    public String getOrderStatus(String orderId) {

        /*
         * Read-only lookup.
         *
         * No database update or order modification.
         */
        return ORDERS.getOrDefault(
                orderId,
                "NOT_FOUND"
        );
    }
}
