package com.virendra.ai.resilience.controller;

import com.virendra.ai.resilience.dto.ResilientChatRequest;
import com.virendra.ai.resilience.dto.ResilientChatResponse;
import com.virendra.ai.resilience.service.ResilientChatService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/*
  Level 8.5 - Resilient Chat Controller

  Endpoint:

  POST /api/resilience/chat

  Responsibilities:

  1. Receive customer message.
  2. Validate request.
  3. Call resilience service.
  4. Return successful response.
*/
@RestController
@RequestMapping("/api/resilience")
public class ResilientChatController {

    /*
      Inject resilience service.
    */
    @Autowired
    private ResilientChatService resilientChatService;

    /*
      Handles customer chat requests.
    */
    @PostMapping("/chat")
    public ResponseEntity<ResilientChatResponse> chat(
            @Valid @RequestBody ResilientChatRequest request) {

        /*
          STEP 1:

          Execute Gemini chat with
          retry and error handling.
        */
        ResilientChatResponse response =
                resilientChatService.chat(request.message());

        /*
          STEP 2:

          Return successful response.
        */
        return ResponseEntity.ok(response);
    }
}
