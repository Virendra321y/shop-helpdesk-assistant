package com.virendra.ai.chat.config;

import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.ChatMemoryRepository;
import org.springframework.ai.chat.memory.InMemoryChatMemoryRepository;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
/*
 * LEVEL 4: Spring configuration for conversation memory.
 *
 * Creates an in-memory repository and a 20-message window
 * ChatMemory bean. MemoryChatService injects ChatMemory
 * and attaches MessageChatMemoryAdvisor to prompts.
 */
public class ChatMemoryConfig {

    /*
     * LEVEL 4: In-memory chat memory repository.
     *
     * InMemoryChatMemoryRepository stores message lists by
     * conversationId inside a ConcurrentHashMap.
     * It is suitable for learning and local testing.
     * Restart clears all conversation history.
     */
    @Bean
    public ChatMemoryRepository chatMemoryRepository() {
        return new InMemoryChatMemoryRepository();
    }

    /*
     * LEVEL 4: Message-window chat memory.
     *
     * MessageWindowChatMemory uses the repository and keeps
     * at most 20 messages for a conversation. Older messages
     * are evicted when the limit is exceeded.
     */
    @Bean
    public ChatMemory chatMemory(ChatMemoryRepository repository) {
        return MessageWindowChatMemory.builder()
                .chatMemoryRepository(repository)
                .maxMessages(20)
                .build();
    }
}
