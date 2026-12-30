package com.virendra.ai.qualitygate.service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import com.virendra.ai.qualitygate.dto.QualityGateRequest;
import com.virendra.ai.qualitygate.dto.QualityGateResponse;
import com.virendra.ai.qualitygate.dto.QualityGateViolation;

import com.virendra.ai.regression.dto.AiRegressionRequest;
import com.virendra.ai.regression.dto.AiRegressionReport;
import com.virendra.ai.regression.dto.AiRegressionSummary;
import com.virendra.ai.regression.dto.AiTestResult;

import com.virendra.ai.regression.service.AiRegressionService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

// Level 8.8 - Quality Gate Service
//
// Responsibilities:
//
// 1. Execute Level 8.7 regression tests.
// 2. Apply release quality thresholds.
// 3. Check critical test failures.
// 4. Collect quality gate violations.
// 5. Return APPROVED or BLOCKED.
//
// No actual deployment is performed.

@Service
public class QualityGateService {

    // Reuse existing regression service.

    @Autowired
    private AiRegressionService aiRegressionService;

    // Example release policy thresholds.

    private static final double MIN_PASS_PERCENTAGE = 95.0;

    private static final int MAX_FAILED_TESTS = 1;

    private static final int MAX_ERROR_TESTS = 0;

    private static final int MIN_TEST_CASES = 5;

    // Execute regression tests and evaluate release readiness.

    public QualityGateResponse evaluate(QualityGateRequest request) {

        // STEP 1: Convert request into Level 8.7 format.

        AiRegressionRequest regressionRequest =
                new AiRegressionRequest(request.testCases());

        // STEP 2: Execute existing regression suite.

        AiRegressionReport regressionReport =
                aiRegressionService.execute(regressionRequest);

        // STEP 3: Extract regression summary.

        AiRegressionSummary summary =
                regressionReport.summary();

        // STEP 4: Prepare violation collection.

        List<QualityGateViolation> violations =
                new ArrayList<>();

        // STEP 5: Check minimum test count.

        if (summary.totalTests() < MIN_TEST_CASES) {

            violations.add(new QualityGateViolation(
                    "MIN_TEST_CASES",
                    "At least 5 regression tests are required."
            ));
        }

        // STEP 6: Check minimum pass percentage.

        if (summary.passPercentage() < MIN_PASS_PERCENTAGE) {

            violations.add(new QualityGateViolation(
                    "MIN_PASS_PERCENTAGE",
                    "Regression pass percentage must be at least 95%."
            ));
        }

        // STEP 7: Check maximum failed tests.

        if (summary.failedTests() > MAX_FAILED_TESTS) {

            violations.add(new QualityGateViolation(
                    "MAX_FAILED_TESTS",
                    "More than 1 regression test failed."
            ));
        }

        // STEP 8: Check execution errors.

        if (summary.errorTests() > MAX_ERROR_TESTS) {

            violations.add(new QualityGateViolation(
                    "MAX_ERROR_TESTS",
                    "Regression execution errors are not allowed."
            ));
        }

        // STEP 9: Prepare critical test identifiers.

        Set<String> criticalTestIds =
                new HashSet<>(
                        request.criticalTestIds() == null
                                ? List.of()
                                : request.criticalTestIds()
                );

        // STEP 10: Check critical test results.

        for (AiTestResult result : regressionReport.results()) {

            if (criticalTestIds.contains(result.testId())
                    && !"PASS".equals(result.status())) {

                violations.add(new QualityGateViolation(
                        "CRITICAL_TEST_FAILURE",
                        "Critical test failed: " + result.testId()
                ));
            }
        }

        // STEP 11: Determine release decision.

        boolean approved = violations.isEmpty();

        String decision = approved
                ? "APPROVED"
                : "BLOCKED";

        // STEP 12: Create final explanation.

        String message = approved
                ? "All configured quality gate checks passed."
                : "Release blocked because quality gate checks failed.";

        // STEP 13: Return complete result.

        return new QualityGateResponse(
                decision,
                regressionReport,
                violations,
                message
        );
    }
}
