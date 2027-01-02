package com.virendra.ai.chat.controller;

import com.virendra.ai.chat.dto.ChatRequest;
import com.virendra.ai.chat.dto.ChatResponse;
import com.virendra.ai.chat.dto.ComplaintAnalysisRequest;
import com.virendra.ai.chat.dto.ComplaintAnalysisResponse;
import com.virendra.ai.chat.dto.MemoryChatRequest;
import com.virendra.ai.chat.dto.MemoryChatResponse;
import com.virendra.ai.chat.dto.ModelConnectionResponse;
import com.virendra.ai.chat.service.ChatService;
import com.virendra.ai.chat.service.ComplaintAnalysisService;
import com.virendra.ai.chat.service.MemoryChatService;
import com.virendra.ai.chat.service.ModelConnectionService;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/chat")
/*
 * LEVELS 0–4: Main chat REST controller.
 *
 * This controller exposes model connection, stateless chat,
 * structured complaint analysis and conversation-memory endpoints.
 * It validates request DTOs and delegates model/business work
 * to the appropriate service class.
 */
public class ChatController {

    private final ChatService chatService;
    private final ComplaintAnalysisService complaintAnalysisService;
    private final MemoryChatService memoryChatService;
    private final ModelConnectionService modelConnectionService;

    public ChatController(
            ChatService chatService,
            ComplaintAnalysisService complaintAnalysisService,
            MemoryChatService memoryChatService,
            ModelConnectionService modelConnectionService) {
        this.chatService = chatService;
        this.complaintAnalysisService = complaintAnalysisService;
        this.memoryChatService = memoryChatService;
        this.modelConnectionService = modelConnectionService;
    }

    /*
     * LEVEL 1: Stateless chat endpoint.
     *
     * @Valid validates ChatRequest before the service is called.
     * ChatServiceImpl sends one message to Gemini without loading
     * previous conversation history.
     */
    @PostMapping
    public ResponseEntity<ChatResponse> chat(
            @Valid @RequestBody ChatRequest request) {
        return ResponseEntity.ok(
                new ChatResponse(chatService.chat(request.message()))
        );
    }

    /*
     * LEVEL 3: Structured complaint analysis endpoint.
     *
     * Gemini output is converted into ComplaintAnalysisResponse.
     * ComplaintAnalysisService validates category and priority
     * against Java allowlists before returning the response.
     */
    @PostMapping("/complaint-analysis")
    public ResponseEntity<ComplaintAnalysisResponse> analyzeComplaint(
            @Valid @RequestBody ComplaintAnalysisRequest request) {
        return ResponseEntity.ok(
                complaintAnalysisService.analyze(request.complaint())
        );
    }

    /*
     * LEVEL 4: Conversation memory endpoint.
     *
     * conversationId selects one isolated chat history.
     * MemoryChatService loads previous messages for that ID,
     * sends the new message to Gemini, then saves the
     * user/assistant messages through the memory advisor.
     */
    @PostMapping("/memory")
    public ResponseEntity<MemoryChatResponse> chatWithMemory(
            @Valid @RequestBody MemoryChatRequest request) {
        return ResponseEntity.ok(
                memoryChatService.chat(
                        request.conversationId(),
                        request.message()
                )
        );
    }

    /*
     * LEVEL 0: Gemini model connection test.
     *
     * This endpoint proves that Spring Boot, Spring AI,
     * configured Gemini model and API key can complete
     * one model request.
     */
    @PostMapping("/model-test")
    public ResponseEntity<ModelConnectionResponse> testModelConnection() {
        return ResponseEntity.ok(modelConnectionService.testConnection());
    }
}
