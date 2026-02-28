package com.functional.testgen.examples;

import com.functional.testgen.adapters.OpenApiParser;
import com.functional.testgen.core.TestGenerationPipeline;
import com.functional.testgen.core.generator.DefaultScenarioGenerator;
import com.functional.testgen.core.renderer.JUnitRenderer;

/**
 * Example: Generate JUnit tests from OpenAPI specification.
 */
public class OpenApiExample {
    public static void main(String[] args) {
        OpenApiParser parser = new OpenApiParser();
        DefaultScenarioGenerator generator = new DefaultScenarioGenerator();
        JUnitRenderer renderer = new JUnitRenderer();

        TestGenerationPipeline pipeline = new TestGenerationPipeline(parser, generator, renderer);
        String generatedTests = pipeline.generate("openapi.yaml");

        System.out.println("=== Generated JUnit Tests ===\n");
        System.out.println(generatedTests);
    }
}
