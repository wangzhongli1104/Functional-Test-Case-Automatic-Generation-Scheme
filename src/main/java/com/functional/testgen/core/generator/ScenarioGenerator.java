package com.functional.testgen.core.generator;

import com.functional.testgen.core.model.TestIntent;

import java.util.List;

/**
 * Expands test intents into additional scenarios using
 * equivalence partitioning, boundary value analysis, etc.
 */
public interface ScenarioGenerator {
    /**
     * Expand the given test intents into more scenarios.
     * @param intents Original test intents
     * @return Expanded list including boundary, negative, etc.
     */
    List<TestIntent> expand(List<TestIntent> intents);
}
