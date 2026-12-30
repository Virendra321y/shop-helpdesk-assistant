package com.virendra.ai.regression.dto;

import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;

public record AiRegressionRequest(

        @NotEmpty(message = "Test cases cannot be empty")
        List<@Valid AiTestCase> testCases

) {
}
