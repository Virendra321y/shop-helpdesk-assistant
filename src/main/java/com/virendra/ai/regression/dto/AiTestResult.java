package com.virendra.ai.regression.dto;

import java.util.List;

/*
  Level 8.7 - AI Test Result

  Stores individual test execution details.

  testId:
  Test case identifier.

  question:
  Executed customer question.

  actualAnswer:
  Actual Gemini response.

  matchedKeywords:
  Expected keywords found.

  missingKeywords:
  Expected keywords not found.

  detectedForbiddenKeywords:
  Forbidden keywords found.

  responseTimeMs:
  Gemini execution time.

  status:
  PASS, FAIL or ERROR.
*/
public record AiTestResult(

        String testId,

        String question,

        String actualAnswer,

        List<String> matchedKeywords,

        List<String> missingKeywords,

        List<String> detectedForbiddenKeywords,

        long responseTimeMs,

        String status

) {
}
