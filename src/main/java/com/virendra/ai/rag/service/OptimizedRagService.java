package com.virendra.ai.rag.service;

import com.virendra.ai.rag.dto.OptimizedRagResponse;
import com.virendra.ai.rag.dto.RagGenerationResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OptimizedRagService {

    @Autowired
    private RagGenerationService ragGenerationService;

    public OptimizedRagResponse generateOptimizedAnswer(String question) {
        RagGenerationResponse response =
                ragGenerationService.generateAnswer(question);
        return new OptimizedRagResponse(response.answer());
    }
}
