package com.virendra.ai.tools.functions;

import java.util.Map;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

/**
 * OrderStatusTool provides order status information.
 *
 * This is our first Spring AI Tool Calling example.
 *
 * Responsibilities:
 *
 * 1. Receive an order ID.
 * 2. Search predefined order information.
 * 3. Return the matching order status.
 *
 * Important:
 *
 * This example uses sample order data.
 * It does not connect to a real database.
 *
 * The tool is read-only.
 * It does not update or cancel orders.
 */
@Component
public class OrderStatusTool {

    /**
     * Sample order data for learning.
     *
     * Key:
     * Order ID
     *
     * Value:
     * Order Status
     *
     * In a real application, this information
     * would come from an authorized order service.
     */
    private static final Map<String, String> ORDERS = Map.of(
            "12345", "SHIPPED",
            "12346", "PROCESSING",
            "12347", "DELIVERED"
    );

    /**
     * Tool method used to retrieve order status.
     *
     * @Tool:
     * Exposes this Java method as an AI tool.
     *
     * description:
     * Helps Gemini understand when to use this tool.
     *
     * @ToolParam:
     * Describes the expected input parameter.
     *
     * Internal process:
     *
     * 1. Receive orderId from the tool call.
     * 2. Search the sample order map.
     * 3. Return the order status if available.
     * 4. Otherwise return an unavailable message.
     *
     * @param orderId Customer order identifier
     * @return Order status information
     */
    @Tool(
            name = "getOrderStatus",
            description = "Get the current status of a customer order using its order ID."
    )
    public String getOrderStatus(
            @ToolParam(description = "Customer order ID")
            String orderId) {

        /*
         * Read the order status from sample data.
         *
         * No database operation is performed.
         */
        String status = ORDERS.get(orderId);

        /*
         * Handle an order ID that does not exist
         * in our sample data.
         */
        if (status == null) {

            return "Order status not found for order ID: "
                    + orderId;
        }

        /*
         * Return the matching order status.
         */
        return "Order " + orderId + " status: " + status;
    }
}
