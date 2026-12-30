package com.virendra.ai.rag.controller;

import com.virendra.ai.rag.dto.RagRequest;
import com.virendra.ai.rag.dto.RagResponse;
import com.virendra.ai.rag.service.RagService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/rag")
public class RagController {

    @Autowired
    private RagService ragService;

    @PostMapping("/chat")
    public ResponseEntity<RagResponse> chat(@Valid @RequestBody RagRequest request) {

        String answer = ragService.askQuestion(request.getQuestion());

        return ResponseEntity.ok(
                new RagResponse(answer)
        );
    }
}
