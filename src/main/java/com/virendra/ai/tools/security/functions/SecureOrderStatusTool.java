package com.virendra.ai.tools.security.functions;

import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

/**
 * LEVEL 6.4: Secure Order Status Tool
 *
 * Purpose:
 * Demonstrate defensive validation and controlled
 * error handling during AI tool execution.
 *
 * Features:
 *
 * 1. Validate order ID.
 * 2. Handle missing values.
 * 3. Handle invalid formats.
 * 4. Handle unknown orders.
 * 5. Return controlled error messages.
 * 6. Log tool execution without sensitive data.
 *
 * Important:
 *
 * This class uses synthetic learning data.
 * Authentication and authorization are NOT
 * implemented in this example.
 */
@Component
public class SecureOrderStatusTool {

    private static final Logger logger =
            LoggerFactory.getLogger(SecureOrderStatusTool.class);

    /**
     * Synthetic order records.
     *
     * In production, data would come from an
     * authorized order management service.
     */
    private static final Map<String, String> ORDERS = Map.of(
            "12345", "SHIPPED",
            "12346", "PROCESSING",
            "12347", "DELIVERED"
    );

    /**
     * Returns order status after validating input.
     *
     * Tool execution flow:
     *
     * 1. Spring AI receives a tool request from Gemini.
     * 2. Spring AI invokes this Java method.
     * 3. Java validates the order ID.
     * 4. Java searches the sample order records.
     * 5. Java returns a controlled result.
     *
     * @param orderId Customer order identifier
     * @return Controlled status or error result
     */
    @Tool(
            name = "getSecureOrderStatus",
            description = """
                    Get the status of a customer order.
                    Use this tool only for order-status questions.
                    Order ID must contain exactly five digits.
                    This tool is read-only.
                    """
    )
    public String getSecureOrderStatus(
            @ToolParam(
                    description = "Exactly five numeric digits"
            )
            String orderId) {

        /*
         * STEP 1: Confirm tool execution.
         *
         * Never log API keys or sensitive
         * customer information.
         */
        logger.info("SecureOrderStatusTool executed");

        /*
         * STEP 2: Validate missing input.
         *
         * Model-generated arguments must not
         * automatically be trusted.
         */
        if (orderId == null || orderId.isBlank()) {

            return "INVALID_INPUT: Order ID is required.";
        }

        /*
         * STEP 3: Validate order ID format.
         *
         * Only exactly five ASCII digits
         * are accepted.
         *
         * Examples:
         *
         * 12345 -> Valid
         * ABC12 -> Invalid
         * 12@45 -> Invalid
         */
        if (!orderId.matches("[0-9]{5}")) {

            return "INVALID_INPUT: Order ID must contain exactly five digits.";
        }

        /*
         * STEP 4: Find order.
         *
         * This is a read-only lookup.
         */
        String status = ORDERS.get(orderId);

        /*
         * STEP 5: Handle unknown order.
         *
         * Do not invent order information.
         */
        if (status == null) {

            return "ORDER_NOT_FOUND: No matching order exists.";
        }

        /*
         * STEP 6: Return successful result.
         *
         * Java returns the actual value
         * from the sample order map.
         */
        return "ORDER_FOUND: " + status;
    }
}
