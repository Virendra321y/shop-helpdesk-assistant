package com.virendra.ai.chat.service;

import com.virendra.ai.chat.dto.ModelConnectionResponse;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
/*
 * LEVEL 0: Gemini model connection test service.
 *
 * This service verifies that Spring AI can use the configured
 * Google Gemini model and complete one simple model request.
 */
public class ModelConnectionService {

    private final ChatClient.Builder chatClientBuilder;

    public ModelConnectionService(ChatClient.Builder chatClientBuilder) {
        this.chatClientBuilder = chatClientBuilder;
    }

    /*
     * LEVEL 0: Model connection test.
     *
     * This method proves that Spring AI can create a configured
     * ChatClient and complete one Gemini request.
     *
     * It does not test RAG, tools, memory or authorization.
     * It only verifies the provider/model request/response path.
     */
    public ModelConnectionResponse testConnection() {
        String answer = chatClientBuilder.build()
                .prompt()
                .system("Reply with exactly: MODEL_CONNECTED")
                .user("Test the Gemini model connection.")
                .call()
                .content();

        return new ModelConnectionResponse(answer, "SUCCESS");
    }
}
