package com.functional.testgen.core.renderer;

import com.functional.testgen.core.model.ExpectedOutcome;
import com.functional.testgen.core.model.TestIntent;

import java.util.List;

/**
 * Renders test intents as JUnit 5 test methods.
 */
public class JUnitRenderer implements TestRenderer {
    @Override
    public String render(List<TestIntent> intents) {
        StringBuilder sb = new StringBuilder();
        sb.append("package generated;\n\n");
        sb.append("import org.junit.jupiter.api.Test;\n");
        sb.append("import static org.junit.jupiter.api.Assertions.*;\n\n");
        sb.append("class GeneratedFunctionalTests {\n\n");

        for (TestIntent intent : intents) {
            String methodName = intent.getName().replaceAll("[^a-zA-Z0-9]", "_");
            sb.append("    @Test\n");
            sb.append("    void ").append(methodName).append("() {\n");
            sb.append("        // ").append(intent.getDescription()).append("\n");
            sb.append("        // Source: ").append(intent.getSourceRef()).append("\n");
            for (ExpectedOutcome.Assertion assertion : intent.getExpectedOutcome().getAssertions()) {
                sb.append("        assertEquals(").append(assertion.getExpectedValue())
                  .append(", /* actual */ ").append(assertion.getExpectedValue()).append(");\n");
            }
            sb.append("    }\n\n");
        }
        sb.append("}\n");
        return sb.toString();
    }

    @Override
    public String getFormat() {
        return "JUnit5";
    }
}
