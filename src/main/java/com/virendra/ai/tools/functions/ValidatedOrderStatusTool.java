package com.virendra.ai.tools.functions;

import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

/**
 * Level 6.2: Validated Order Status Tool.
 *
 * This class demonstrates:
 *
 * 1. Tool definition using @Tool.
 * 2. Parameter description using @ToolParam.
 * 3. Order ID format validation.
 * 4. Handling unknown order IDs.
 * 5. Safe tool execution logging.
 *
 * This is a read-only tool.
 *
 * It uses synthetic order data for learning.
 */
@Component
public class ValidatedOrderStatusTool {

    /**
     * Logger used to confirm tool execution.
     *
     * Do not log sensitive customer details
     * or complete order information in production.
     */
    private static final Logger logger =
            LoggerFactory.getLogger(ValidatedOrderStatusTool.class);

    /**
     * Synthetic order data.
     *
     * Order IDs are exactly five digits
     * for this learning example.
     */
    private static final Map<String, String> ORDERS = Map.of(
            "12345", "SHIPPED",
            "12346", "PROCESSING",
            "12347", "DELIVERED"
    );

    /**
     * Retrieves the status of an order.
     *
     * Tool name:
     * getValidatedOrderStatus
     *
     * Parameter:
     * orderId - Exactly five numeric digits.
     *
     * Validation:
     *
     * 1. Reject null or blank order IDs.
     * 2. Reject IDs containing non-numeric characters.
     * 3. Reject IDs not exactly five digits long.
     * 4. Return NOT_FOUND for unknown valid IDs.
     * 5. Return the status for existing IDs.
     *
     * Important:
     *
     * @ToolParam describes the parameter to Gemini.
     * Actual validation happens inside Java code.
     *
     * @param orderId Customer order identifier
     * @return Safe order status result
     */
    @Tool(
            name = "getValidatedOrderStatus",
            description = """
                    Retrieves the status of a customer order.
                    Use this tool when the customer asks about
                    an order status and provides an order ID.
                    The order ID must contain exactly five digits.
                    """
    )
    public String getValidatedOrderStatus(
            @ToolParam(
                    description = "Order ID containing exactly five numeric digits"
            )
            String orderId) {

        /*
         * Log that the tool was executed.
         *
         * We intentionally avoid logging
         * the customer's order ID.
         */
        logger.info("ValidatedOrderStatusTool executed");

        /*
         * STEP 1: Check null or blank input.
         *
         * Gemini might provide an empty value.
         * Never assume model-generated arguments
         * are valid.
         */
        if (orderId == null || orderId.isBlank()) {

            return "INVALID_ORDER_ID: Order ID is required.";
        }

        /*
         * STEP 2: Validate format.
         *
         * \\d{5} means exactly five digits.
         *
         * We use [0-9]{5} to accept only
         * ASCII numeric digits.
         */
        if (!orderId.matches("[0-9]{5}")) {

            return "INVALID_ORDER_ID: Order ID must contain exactly five digits.";
        }

        /*
         * STEP 3: Search sample order data.
         *
         * The order ID format is valid.
         * Now check whether the order exists.
         */
        String status = ORDERS.get(orderId);

        /*
         * STEP 4: Handle unknown order.
         */
        if (status == null) {

            return "ORDER_NOT_FOUND: No order exists for the provided ID.";
        }

        /*
         * STEP 5: Return valid order status.
         */
        return "ORDER_FOUND: Status is " + status;
    }
}
