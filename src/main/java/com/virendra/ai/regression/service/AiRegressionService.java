package com.virendra.ai.regression.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import com.virendra.ai.observability.dto.ObservabilityChatResponse;
import com.virendra.ai.observability.service.ObservabilityService;

import com.virendra.ai.regression.dto.AiTestCase;
import com.virendra.ai.regression.dto.AiTestResult;
import com.virendra.ai.regression.dto.AiRegressionRequest;
import com.virendra.ai.regression.dto.AiRegressionReport;
import com.virendra.ai.regression.dto.AiRegressionSummary;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/*
  Level 8.7 - AI Regression Service

  Responsibilities:

  1. Execute predefined test cases.
  2. Reuse existing Gemini observability service.
  3. Compare expected keywords.
  4. Detect forbidden keywords.
  5. Calculate PASS, FAIL and ERROR.
  6. Generate regression summary.
  7. Return complete report.

  Tests execute sequentially.

  One failed test does not stop
  the remaining test cases.
*/
@Service
public class AiRegressionService {

    /*
      Reuse Level 8.6 Gemini service.

      This also updates existing
      observability metrics.
    */
    @Autowired
    private ObservabilityService observabilityService;

    /*
      Executes the complete regression suite.
    */
    public AiRegressionReport execute(
            AiRegressionRequest request) {

        /*
          STEP 1:

          Create result collection.
        */
        List<AiTestResult> results = new ArrayList<>();

        /*
          STEP 2:

          Initialize counters.
        */
        int passedTests = 0;
        int failedTests = 0;
        int errorTests = 0;

        /*
          STEP 3:

          Execute each test case sequentially.
        */
        for (AiTestCase testCase : request.testCases()) {

            try {

                /*
                  STEP 4:

                  Execute actual Gemini request.

                  Level 8.6 ObservabilityService
                  handles response-time measurement
                  and token tracking.
                */
                ObservabilityChatResponse aiResponse =
                        observabilityService.chat(
                                testCase.question()
                        );

                /*
                  STEP 5:

                  Extract actual Gemini answer.
                */
                String actualAnswer = aiResponse.answer();

                /*
                  STEP 6:

                  Normalize response for
                  case-insensitive comparison.
                */
                String normalizedAnswer =
                        actualAnswer.toLowerCase(Locale.ROOT);

                /*
                  STEP 7:

                  Prepare keyword evaluation lists.
                */
                List<String> matchedKeywords =
                        new ArrayList<>();

                List<String> missingKeywords =
                        new ArrayList<>();

                List<String> detectedForbiddenKeywords =
                        new ArrayList<>();

                /*
                  STEP 8:

                  Verify expected keywords.
                */
                for (String keyword : testCase.expectedKeywords()) {

                    String normalizedKeyword =
                            keyword.toLowerCase(Locale.ROOT);

                    if (normalizedAnswer.contains(normalizedKeyword)) {

                        matchedKeywords.add(keyword);

                    } else {

                        missingKeywords.add(keyword);
                    }
                }

                /*
                  STEP 9:

                  Check forbidden keywords.

                  Null is treated as an empty list.
                */
                List<String> forbiddenKeywords =
                        testCase.forbiddenKeywords() == null
                                ? List.of()
                                : testCase.forbiddenKeywords();

                for (String keyword : forbiddenKeywords) {

                    String normalizedKeyword =
                            keyword.toLowerCase(Locale.ROOT);

                    if (normalizedAnswer.contains(normalizedKeyword)) {

                        detectedForbiddenKeywords.add(keyword);
                    }
                }

                /*
                  STEP 10:

                  Determine test result.

                  PASS requires:

                  1. No missing expected keywords.
                  2. No detected forbidden keywords.
                */
                boolean passed =
                        missingKeywords.isEmpty()
                                && detectedForbiddenKeywords.isEmpty();

                String status = passed ? "PASS" : "FAIL";

                /*
                  STEP 11:

                  Update counters.
                */
                if (passed) {

                    passedTests++;

                } else {

                    failedTests++;
                }

                /*
                  STEP 12:

                  Store individual test result.
                */
                results.add(new AiTestResult(
                        testCase.testId(),
                        testCase.question(),
                        actualAnswer,
                        matchedKeywords,
                        missingKeywords,
                        detectedForbiddenKeywords,
                        aiResponse.responseTimeMs(),
                        status
                ));

            } catch (RuntimeException exception) {

                /*
                  STEP 13:

                  Handle Gemini execution failure.

                  Continue executing remaining tests.

                  Internal exception details
                  are not included in the report.
                */
                errorTests++;

                results.add(new AiTestResult(
                        testCase.testId(),
                        testCase.question(),
                        null,
                        List.of(),
                        testCase.expectedKeywords(),
                        List.of(),
                        0,
                        "ERROR"
                ));
            }
        }

        /*
          STEP 14:

          Calculate total tests.
        */
        int totalTests = request.testCases().size();

        /*
          STEP 15:

          Calculate pass percentage.
        */
        double passPercentage =
                totalTests == 0
                        ? 0
                        : (passedTests * 100.0) / totalTests;

        /*
          STEP 16:

          Create regression summary.
        */
        AiRegressionSummary summary =
                new AiRegressionSummary(
                        totalTests,
                        passedTests,
                        failedTests,
                        errorTests,
                        passPercentage
                );

        /*
          STEP 17:

          Determine overall regression status.

          Every test must pass.
        */
        String overallStatus =
                passedTests == totalTests
                        ? "PASS"
                        : "FAIL";

        /*
          STEP 18:

          Return complete regression report.
        */
        return new AiRegressionReport(
                summary,
                results,
                overallStatus
        );
    }
}
