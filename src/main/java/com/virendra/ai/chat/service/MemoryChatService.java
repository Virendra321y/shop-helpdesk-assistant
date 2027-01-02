package com.virendra.ai.chat.service;

import com.virendra.ai.chat.dto.MemoryChatResponse;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.stereotype.Service;

@Service
/*
 * LEVEL 4: Conversation-memory chat service.
 *
 * MessageChatMemoryAdvisor loads prior messages for a
 * conversationId, adds the current user message, sends
 * the complete prompt to Gemini, and saves the response.
 */
public class MemoryChatService {

    private static final String SYSTEM_PROMPT = """
            You are a Shop Helpdesk Assistant.

            Rules:
            1. Use prior conversation messages when they help.
            2. Answer politely in simple Hindi.
            3. Do not invent order IDs, statuses, policies or facts.
            4. If a required detail is missing, ask for it.
            5. Keep answers short and understandable.
            """;

    private final ChatClient.Builder chatClientBuilder;
    private final ChatMemory chatMemory;

    public MemoryChatService(
            ChatClient.Builder chatClientBuilder,
            ChatMemory chatMemory) {
        this.chatClientBuilder = chatClientBuilder;
        this.chatMemory = chatMemory;
    }

    /*
     * LEVEL 4: Conversation memory flow.
     *
     * STEP 1: Create MessageChatMemoryAdvisor for this
     *         conversationId.
     * STEP 2: Attach advisor to the ChatClient prompt.
     * STEP 3: Advisor loads previous messages for this ID.
     * STEP 4: User message is sent to Gemini with history.
     * STEP 5: Advisor saves the new user message.
     * STEP 6: Advisor saves the assistant response.
     *
     * A different conversationId selects a different history.
     * The current repository memory is in-memory and is lost
     * after application restart.
     */
    public MemoryChatResponse chat(
            String conversationId,
            String message) {
        MessageChatMemoryAdvisor advisor =
                MessageChatMemoryAdvisor.builder(chatMemory)
                        .conversationId(conversationId)
                        .build();

        String answer = chatClientBuilder.build()
                .prompt()
                .advisors(advisor)
                .system(SYSTEM_PROMPT)
                .user(message)
                .call()
                .content();

        return new MemoryChatResponse(conversationId, answer);
    }
}
