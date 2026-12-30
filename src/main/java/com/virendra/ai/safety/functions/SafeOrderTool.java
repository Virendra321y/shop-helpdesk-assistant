package com.virendra.ai.safety.functions;

import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

/**
 * LEVEL 6.6: Safe Order Tool
 *
 * This class demonstrates safe tool execution.
 *
 * Features:
 *
 * 1. Read-only order lookup.
 * 2. Order ID validation.
 * 3. Controlled error responses.
 * 4. No order modification methods.
 * 5. Tool execution logging.
 *
 * Important:
 *
 * This example uses synthetic order data.
 * It does not provide real authentication
 * or customer-level authorization.
 */
@Component
public class SafeOrderTool {

    /**
     * Logger used for tool execution tracking.
     *
     * Sensitive customer data is not logged.
     */
    private static final Logger logger =
            LoggerFactory.getLogger(SafeOrderTool.class);

    /**
     * Synthetic order records.
     *
     * These values are used only for learning.
     */
    private static final Map<String, String> ORDERS = Map.of(
            "12345", "SHIPPED",
            "12346", "PROCESSING",
            "12347", "DELIVERED"
    );

    /**
     * Read-only order status lookup.
     *
     * Business rules:
     *
     * 1. Order ID is required.
     * 2. Order ID must contain exactly five digits.
     * 3. Unknown order returns ORDER_NOT_FOUND.
     * 4. Existing order returns its status.
     * 5. No data modification is performed.
     *
     * @param orderId Customer order identifier
     * @return Controlled tool result
     */
    @Tool(
            name = "getSafeOrderStatus",
            description = """
                    Read-only tool to retrieve order status.
                    Use when customers ask about an order.
                    Requires a five-digit order ID.
                    Does not cancel, refund, or modify orders.
                    """
    )
    public String getSafeOrderStatus(
            @ToolParam(description = "Five-digit order ID")
            String orderId) {

        /*
         * Confirm execution.
         *
         * Avoid logging order IDs or sensitive details.
         */
        logger.info("SafeOrderTool executed");

        /*
         * STEP 1: Validate missing input.
         */
        if (orderId == null || orderId.isBlank()) {

            return "INVALID_INPUT: Order ID is required.";
        }

        /*
         * STEP 2: Validate format.
         *
         * Only five numeric digits are accepted.
         */
        if (!orderId.matches("[0-9]{5}")) {

            return "INVALID_INPUT: Order ID must contain five digits.";
        }

        /*
         * STEP 3: Search synthetic order records.
         */
        String status = ORDERS.get(orderId);

        /*
         * STEP 4: Handle unknown order.
         */
        if (status == null) {

            return "ORDER_NOT_FOUND: No matching order exists.";
        }

        /*
         * STEP 5: Return read-only status.
         */
        return "ORDER_FOUND: " + status;
    }
}
