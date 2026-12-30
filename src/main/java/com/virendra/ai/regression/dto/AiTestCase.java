package com.virendra.ai.regression.dto;

import java.util.List;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

/*
  Level 8.7 - AI Test Case

  Represents one regression test.

  testId:
  Unique identifier for the test case.

  question:
  Customer question sent to Gemini.

  expectedKeywords:
  Words expected in the AI response.

  forbiddenKeywords:
  Words that must not appear in the response.
*/
public record AiTestCase(

        @NotBlank(message = "Test ID is required")
        String testId,

        @NotBlank(message = "Question is required")
        String question,

        @NotEmpty(message = "Expected keywords cannot be empty")
        List<@NotBlank String> expectedKeywords,

        List<@NotBlank String> forbiddenKeywords

) {
}
