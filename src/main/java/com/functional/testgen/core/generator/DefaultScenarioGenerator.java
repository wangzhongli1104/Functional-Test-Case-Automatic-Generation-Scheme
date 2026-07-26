package com.functional.testgen.core.generator;

import com.functional.testgen.core.model.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Default implementation: passes through intents without expansion.
 * Can be extended for equivalence partitioning and boundary analysis.
 */
public class DefaultScenarioGenerator implements ScenarioGenerator {
    @Override
    public List<TestIntent> expand(List<TestIntent> intents) {
        return new ArrayList<>(intents);
    }
}
