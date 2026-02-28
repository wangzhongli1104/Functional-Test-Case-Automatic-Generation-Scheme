package com.functional.testgen.adapters;

import com.functional.testgen.core.model.*;
import com.functional.testgen.core.parser.InputParser;

import java.util.*;

/**
 * Parse OpenAPI specification and generate test intents for each endpoint.
 */
public class OpenApiParser implements InputParser {

    @Override
    public List<TestIntent> parse(Object source) {
        // Placeholder: integrate with Swagger/OpenAPI parser
        // For now returns sample structure
        List<TestIntent> intents = new ArrayList<>();
        InputSpec input = new InputSpec("userId", "integer", 1, List.of("required"), "valid");
        ExpectedOutcome.Assertion assertion = new ExpectedOutcome.Assertion("status", "equals", 200);
        ExpectedOutcome outcome = new ExpectedOutcome("200", List.of(assertion), List.of());
        Map<String, InputSpec> inputs = Map.of("userId", input);
        TestIntent intent = new TestIntent(
            "TC-001", "Get user by valid ID", "Verify user retrieval with valid ID",
            "paths./users/{id}.get", List.of("User exists"), inputs, outcome,
            TestIntent.TestCategory.POSITIVE, "high"
        );
        intents.add(intent);
        return intents;
    }
}
