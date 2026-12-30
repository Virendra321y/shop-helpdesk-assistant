package com.virendra.ai.regression.dto;

import java.util.List;

/*
  Level 8.7 - Regression Report

  Contains:

  1. Overall regression summary.
  2. Individual test execution results.
  3. Overall regression status.
*/
public record AiRegressionReport(

        AiRegressionSummary summary,

        List<AiTestResult> results,

        String overallStatus

) {
}
