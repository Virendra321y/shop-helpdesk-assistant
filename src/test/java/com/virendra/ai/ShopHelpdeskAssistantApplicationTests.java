package com.virendra.ai;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = "shop.helpdesk.ingestion.enabled=false")
class ShopHelpdeskAssistantApplicationTests {

    @Test
    void contextLoads() {
    }
}
