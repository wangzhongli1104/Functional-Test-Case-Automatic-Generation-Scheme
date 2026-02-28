package com.functional.testgen.core;

import com.functional.testgen.core.generator.ScenarioGenerator;
import com.functional.testgen.core.model.TestIntent;
import com.functional.testgen.core.parser.InputParser;
import com.functional.testgen.core.renderer.TestRenderer;

import java.util.List;

/**
 * Main pipeline for functional test case generation.
 * Orchestrates: Parse -> Expand -> Render
 */
public class TestGenerationPipeline {
    private final InputParser parser;
    private final ScenarioGenerator scenarioGenerator;
    private final TestRenderer renderer;

    public TestGenerationPipeline(InputParser parser,
                                  ScenarioGenerator scenarioGenerator,
                                  TestRenderer renderer) {
        this.parser = parser;
        this.scenarioGenerator = scenarioGenerator;
        this.renderer = renderer;
    }

    public String generate(Object inputSource) {
        List<TestIntent> intents = parser.parse(inputSource);
        List<TestIntent> expanded = scenarioGenerator.expand(intents);
        return renderer.render(expanded);
    }
}
