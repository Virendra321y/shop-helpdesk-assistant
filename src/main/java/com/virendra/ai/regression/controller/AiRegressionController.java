package com.virendra.ai.regression.controller;

import com.virendra.ai.regression.dto.AiRegressionRequest;
import com.virendra.ai.regression.dto.AiRegressionReport;
import com.virendra.ai.regression.service.AiRegressionService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/*
  Level 8.7 - AI Regression Controller

  Endpoint:

  POST /api/regression/run

  Responsibilities:

  1. Receive regression test cases.
  2. Validate test configuration.
  3. Execute regression suite.
  4. Return complete test report.
*/
@RestController
@RequestMapping("/api/regression")
public class AiRegressionController {

    /*
      Inject regression service.
    */
    @Autowired
    private AiRegressionService aiRegressionService;

    /*
      Executes AI regression tests.
    */
    @PostMapping("/run")
    public ResponseEntity<AiRegressionReport> run(
            @Valid @RequestBody AiRegressionRequest request) {

        /*
          STEP 1:

          Execute regression suite.
        */
        AiRegressionReport report =
                aiRegressionService.execute(request);

        /*
          STEP 2:

          Return complete report.
        */
        return ResponseEntity.ok(report);
    }
}
