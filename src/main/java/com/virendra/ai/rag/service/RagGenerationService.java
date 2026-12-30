package com.virendra.ai.rag.service;

import com.virendra.ai.rag.dto.RagContextResponse;
import com.virendra.ai.rag.dto.RagGenerationResponse;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RagGenerationService {

    @Autowired
    private ChatClient.Builder chatClientBuilder;

    @Autowired
    private RagContextService ragContextService;

    public RagGenerationResponse generateAnswer(String question) {
        RagContextResponse context = ragContextService.prepareContext(question);
        ChatClient chatClient = chatClientBuilder.build();
        String answer = chatClient.prompt()
                .user(context.augmentedPrompt())
                .call()
                .content();
        return new RagGenerationResponse(answer);
    }
}
