package com.virendra.shophelpdesk.service.impl;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

import com.virendra.shophelpdesk.service.ChatService;
import com.virendra.shophelpdesk.exception.AiServiceException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class OpenAIChatService implements ChatService {

    private static final Logger log =
            LoggerFactory.getLogger(OpenAIChatService.class);

    private final ChatClient chatClient;

    public OpenAIChatService(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @Override
    public String generateAnswer(String message) {

        try {
            log.info("Processing AI chat request");

            String answer = chatClient.prompt()
                    .user(message)
                    .call()
                    .content();

            if (answer == null || answer.isBlank()) {
                throw new AiServiceException(
                        "AI model returned an empty response");
            }

            return answer;

        } catch (AiServiceException ex) {
            throw ex;

        } catch (Exception ex) {
            log.error("Error while communicating with AI provider", ex);

            throw new AiServiceException(
                    "Unable to generate AI response", ex);
        }
    }
}

