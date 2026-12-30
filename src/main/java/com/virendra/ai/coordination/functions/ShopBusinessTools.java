package com.virendra.ai.coordination.functions;

import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

/**
 * LEVEL 6.5: Shop Business Tools
 *
 * This class contains multiple read-only tools
 * used by the Shop Helpdesk Assistant.
 *
 * Available business capabilities:
 *
 * 1. Check order status.
 * 2. Check product availability.
 * 3. Get shop opening hours.
 *
 * Important:
 *
 * This implementation uses synthetic learning data.
 * No real customer orders or inventory are accessed.
 */
@Component
public class ShopBusinessTools {

    private static final Logger logger =
            LoggerFactory.getLogger(ShopBusinessTools.class);

    /**
     * Synthetic order records.
     */
    private static final Map<String, String> ORDERS = Map.of(
            "12345", "SHIPPED",
            "12346", "PROCESSING",
            "12347", "DELIVERED"
    );

    /**
     * Synthetic product inventory.
     */
    private static final Map<String, Integer> PRODUCTS = Map.of(
            "P101", 15,
            "P102", 0,
            "P103", 8
    );

    /**
     * BUSINESS FEATURE 1: Order Status
     *
     * Purpose:
     * Retrieve the status of a customer order.
     *
     * Business rules:
     *
     * 1. Order ID must contain exactly five digits.
     * 2. Unknown orders return ORDER_NOT_FOUND.
     * 3. Existing orders return their status.
     *
     * This tool does not update order data.
     *
     * @param orderId Customer order identifier
     * @return Order status result
     */
    @Tool(
            name = "getShopOrderStatus",
            description = "Get the current status of a shop order using a five-digit order ID."
    )
    public String getShopOrderStatus(
            @ToolParam(description = "Five-digit order ID")
            String orderId) {

        /*
         * Confirm execution without logging order ID.
         */
        logger.info("Tool executed: getShopOrderStatus");

        /*
         * Validate order ID.
         */
        if (orderId == null ||
                !orderId.matches("[0-9]{5}")) {

            return "INVALID_ORDER_ID";
        }

        /*
         * Search order records.
         */
        String status = ORDERS.get(orderId);

        if (status == null) {

            return "ORDER_NOT_FOUND";
        }

        return "ORDER_STATUS: " + status;
    }

    /**
     * BUSINESS FEATURE 2: Product Availability
     *
     * Purpose:
     * Check whether a product is in stock.
     *
     * Business rules:
     *
     * 1. Product ID must match P followed by three digits.
     * 2. Unknown products return PRODUCT_NOT_FOUND.
     * 3. Zero quantity means OUT_OF_STOCK.
     * 4. Positive quantity means IN_STOCK.
     *
     * @param productId Product identifier
     * @return Product availability result
     */
    @Tool(
            name = "getShopProductAvailability",
            description = "Check product stock availability using a product ID such as P101."
    )
    public String getShopProductAvailability(
            @ToolParam(description = "Product ID such as P101")
            String productId) {

        /*
         * Confirm tool execution.
         */
        logger.info("Tool executed: getShopProductAvailability");

        /*
         * Validate product ID.
         */
        if (productId == null ||
                !productId.matches("P[0-9]{3}")) {

            return "INVALID_PRODUCT_ID";
        }

        /*
         * Search product inventory.
         */
        Integer quantity = PRODUCTS.get(productId);

        if (quantity == null) {

            return "PRODUCT_NOT_FOUND";
        }

        if (quantity == 0) {

            return "OUT_OF_STOCK";
        }

        return "IN_STOCK: " + quantity + " units available";
    }

    /**
     * BUSINESS FEATURE 3: Shop Opening Hours
     *
     * Purpose:
     * Return shop opening and closing hours.
     *
     * This tool requires no parameters.
     *
     * @return Shop opening hours
     */
    @Tool(
            name = "getShopBusinessHours",
            description = "Get the shop opening and closing hours."
    )
    public String getShopBusinessHours() {

        /*
         * Confirm tool execution.
         */
        logger.info("Tool executed: getShopBusinessHours");

        /*
         * Return synthetic opening hours.
         */
        return """
                Monday to Saturday: 9:00 AM to 8:00 PM.
                Sunday: Closed.
                """;
    }
}
