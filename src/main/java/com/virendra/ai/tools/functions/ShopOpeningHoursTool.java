package com.virendra.ai.tools.functions;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

/**
 * Level 6.3: Shop Opening Hours Tool.
 *
 * Purpose:
 *
 * Return the shop's configured opening hours.
 *
 * This tool does not require parameters.
 *
 * The opening hours are sample data
 * used only for learning.
 */
@Component
public class ShopOpeningHoursTool {

    /**
     * Logger used to verify tool execution.
     */
    private static final Logger logger =
            LoggerFactory.getLogger(ShopOpeningHoursTool.class);

    /**
     * Returns shop opening hours.
     *
     * Gemini can select this tool when
     * customers ask about opening or closing times.
     *
     * @return Shop opening hours
     */
    @Tool(
            name = "getShopOpeningHours",
            description = """
                    Get the shop opening and closing hours.
                    Use this tool when customers ask
                    when the shop opens or closes.
                    """
    )
    public String getShopOpeningHours() {

        /*
         * Confirm actual Java method execution.
         */
        logger.info("ShopOpeningHoursTool executed");

        /*
         * Return sample opening hours.
         */
        return """
                Monday to Saturday: 9:00 AM to 8:00 PM.
                Sunday: Closed.
                """;
    }
}
