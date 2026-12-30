package com.virendra.ai.tools.functions;

import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

/**
 * Level 6.3: Product Availability Tool.
 *
 * Purpose:
 *
 * 1. Receive product ID.
 * 2. Check product availability.
 * 3. Return stock information.
 *
 * This tool uses synthetic product data
 * for learning purposes.
 *
 * No database is required.
 */
@Component
public class ProductAvailabilityTool {

    /**
     * Logger used to verify actual tool execution.
     */
    private static final Logger logger =
            LoggerFactory.getLogger(ProductAvailabilityTool.class);

    /**
     * Sample product inventory.
     *
     * Key:
     * Product ID
     *
     * Value:
     * Available stock quantity
     */
    private static final Map<String, Integer> PRODUCTS = Map.of(
            "P101", 15,
            "P102", 0,
            "P103", 8
    );

    /**
     * Checks product availability.
     *
     * @Tool:
     * Exposes this method to Gemini.
     *
     * @ToolParam:
     * Describes the product ID parameter.
     *
     * Internal process:
     *
     * 1. Receive product ID.
     * 2. Validate product ID.
     * 3. Search sample inventory.
     * 4. Return stock information.
     *
     * @param productId Product identifier
     * @return Product availability result
     */
    @Tool(
            name = "checkProductAvailability",
            description = """
                    Check whether a shop product is available.
                    Use this tool when customers ask about
                    product stock or availability.
                    """
    )
    public String checkProductAvailability(
            @ToolParam(
                    description = "Product ID, for example P101"
            )
            String productId) {

        /*
         * Confirm that this tool executed.
         */
        logger.info("ProductAvailabilityTool executed");

        /*
         * Validate product ID.
         *
         * Expected format:
         * P followed by exactly three digits.
         */
        if (productId == null ||
                !productId.matches("P[0-9]{3}")) {

            return "INVALID_PRODUCT_ID: Expected format P101.";
        }

        /*
         * Search product inventory.
         */
        Integer quantity = PRODUCTS.get(productId);

        /*
         * Handle unknown product.
         */
        if (quantity == null) {

            return "PRODUCT_NOT_FOUND: Product does not exist.";
        }

        /*
         * Handle out-of-stock product.
         */
        if (quantity == 0) {

            return "OUT_OF_STOCK: Product is currently unavailable.";
        }

        /*
         * Return available quantity.
         */
        return "IN_STOCK: Available quantity is " + quantity;
    }
}
