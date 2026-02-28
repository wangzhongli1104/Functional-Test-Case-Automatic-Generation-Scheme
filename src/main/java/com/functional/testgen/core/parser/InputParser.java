package com.functional.testgen.core.parser;

import com.functional.testgen.core.model.TestIntent;

import java.util.List;

/**
 * Interface for parsing input sources into test intents.
 * Implementations: RequirementsParser, OpenApiParser, ModelParser, etc.
 */
public interface InputParser {
    /**
     * Parse the given input and produce a list of test intents.
     * @param source The raw input (file path, content, or URI)
     * @return List of test intents
     */
    List<TestIntent> parse(Object source);
}
