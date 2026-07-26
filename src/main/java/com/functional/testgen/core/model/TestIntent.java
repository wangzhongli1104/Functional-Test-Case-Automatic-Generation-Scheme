package com.functional.testgen.core.model;

import java.util.*;

/**
 * Internal representation of a test intent - what we want to verify.
 * Used as intermediate format before rendering to executable tests.
 */
public class TestIntent {
    private final String id;
    private final String name;
    private final String description;
    private final String sourceRef;
    private final List<String> preconditions;
    private final Map<String, InputSpec> inputs;
    private final ExpectedOutcome expectedOutcome;
    private final TestCategory category;
    private final String priority;

    public TestIntent(String id, String name, String description, String sourceRef,
                      List<String> preconditions, Map<String, InputSpec> inputs,
                      ExpectedOutcome expectedOutcome, TestCategory category, String priority) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.sourceRef = sourceRef;
        this.preconditions = preconditions != null ? new ArrayList<>(preconditions) : new ArrayList<>();
        this.inputs = inputs != null ? new LinkedHashMap<>(inputs) : new LinkedHashMap<>();
        this.expectedOutcome = expectedOutcome;
        this.category = category != null ? category : TestCategory.POSITIVE;
        this.priority = priority != null ? priority : "medium";
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public String getSourceRef() { return sourceRef; }
    public List<String> getPreconditions() { return Collections.unmodifiableList(preconditions); }
    public Map<String, InputSpec> getInputs() { return Collections.unmodifiableMap(inputs); }
    public ExpectedOutcome getExpectedOutcome() { return expectedOutcome; }
    public TestCategory getCategory() { return category; }
    public String getPriority() { return priority; }

    public enum TestCategory { POSITIVE, NEGATIVE, BOUNDARY, ERROR }
}
