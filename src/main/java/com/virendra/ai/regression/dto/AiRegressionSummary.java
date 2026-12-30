package com.virendra.ai.regression.dto;

/*
  Level 8.7 - Regression Summary

  Contains overall test statistics.

  totalTests:
  Total executed test cases.

  passedTests:
  Number of passed tests.

  failedTests:
  Number of failed tests.

  errorTests:
  Number of execution errors.

  passPercentage:
  Percentage of passed tests.
*/
public record AiRegressionSummary(

        int totalTests,

        int passedTests,

        int failedTests,

        int errorTests,

        double passPercentage

) {
}
