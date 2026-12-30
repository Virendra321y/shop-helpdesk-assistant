package com.virendra.ai.observability.controller;

import com.virendra.ai.observability.dto.ObservabilityChatRequest;
import com.virendra.ai.observability.dto.ObservabilityChatResponse;
import com.virendra.ai.observability.dto.AiMetricsResponse;

import com.virendra.ai.observability.service.ObservabilityService;
import com.virendra.ai.observability.service.AiMetricsService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/*
  Level 8.6 - Observability Controller

  Endpoints:

  POST /api/observability/chat

  GET /api/observability/metrics

  Responsibilities:

  1. Execute monitored Gemini requests.
  2. Return aggregated AI metrics.
*/
@RestController
@RequestMapping("/api/observability")
public class ObservabilityController {

    /*
      Inject monitored chat service.
    */
    @Autowired
    private ObservabilityService observabilityService;

    /*
      Inject metrics service.
    */
    @Autowired
    private AiMetricsService aiMetricsService;

    /*
      Endpoint 1:

      Execute Gemini request with monitoring.
    */
    @PostMapping("/chat")
    public ResponseEntity<ObservabilityChatResponse> chat(
            @Valid @RequestBody ObservabilityChatRequest request) {

        /*
          Execute monitored chat.
        */
        ObservabilityChatResponse response =
                observabilityService.chat(request.message());

        return ResponseEntity.ok(response);
    }

    /*
      Endpoint 2:

      Return aggregated application metrics.
    */
    @GetMapping("/metrics")
    public ResponseEntity<AiMetricsResponse> metrics() {

        /*
          Retrieve current metrics.
        */
        AiMetricsResponse response =
                aiMetricsService.getMetrics();

        return ResponseEntity.ok(response);
    }
}
