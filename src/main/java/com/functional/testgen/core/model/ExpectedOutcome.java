package com.functional.testgen.core.model;

import java.util.*;

/**
 * Expected outcome of a test - status, assertions, and side effects.
 */
public class ExpectedOutcome {
    private final String status;
    private final List<Assertion> assertions;
    private final List<String> sideEffects;

    public ExpectedOutcome(String status, List<Assertion> assertions, List<String> sideEffects) {
        this.status = status;
        this.assertions = assertions != null ? new ArrayList<>(assertions) : new ArrayList<>();
        this.sideEffects = sideEffects != null ? new ArrayList<>(sideEffects) : new ArrayList<>();
    }

    public String getStatus() { return status; }
    public List<Assertion> getAssertions() { return Collections.unmodifiableList(assertions); }
    public List<String> getSideEffects() { return Collections.unmodifiableList(sideEffects); }

    public static class Assertion {
        private final String target;
        private final String operator;
        private final Object expectedValue;

        public Assertion(String target, String operator, Object expectedValue) {
            this.target = target;
            this.operator = operator;
            this.expectedValue = expectedValue;
        }

        public String getTarget() { return target; }
        public String getOperator() { return operator; }
        public Object getExpectedValue() { return expectedValue; }
    }
}
