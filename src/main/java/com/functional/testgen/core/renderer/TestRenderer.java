package com.functional.testgen.core.renderer;

import com.functional.testgen.core.model.TestIntent;

import java.util.List;

/**
 * Renders test intents into executable test code.
 * Implementations: JUnitRenderer, PytestRenderer, RestAssuredRenderer, etc.
 */
public interface TestRenderer {
    /**
     * Render test intents to executable test source code.
     * @param intents Test intents to render
     * @return Generated test code as string
     */
    String render(List<TestIntent> intents);

    /**
     * Supported output format identifier.
     */
    String getFormat();
}
