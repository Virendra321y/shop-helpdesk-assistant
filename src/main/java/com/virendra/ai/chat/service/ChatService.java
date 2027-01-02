package com.virendra.ai.chat.service;

/*
 * LEVEL 1: Stateless chat service contract.
 *
 * Implementations receive one customer message and return
 * one generated answer. The contract does not contain
 * conversationId or history, so it remains stateless.
 */
public interface ChatService {
    String chat(String message);
}
