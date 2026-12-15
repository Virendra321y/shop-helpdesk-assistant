package com.virendra.shophelpdesk.controller;

import com.virendra.shophelpdesk.dto.request.response.ChatResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.virendra.shophelpdesk.dto.request.ChatRequest;
import com.virendra.shophelpdesk.service.ChatService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @PostMapping
    public ResponseEntity<ChatResponse> chat(
            @Valid @RequestBody ChatRequest request) {

        String answer = chatService.generateAnswer(
                request.message());

        ChatResponse response = new ChatResponse(answer);

        return ResponseEntity.ok(response);
    }
}
