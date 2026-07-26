package com.functional.testgen.core.model;

import java.util.*;

/**
 * Specification of an input parameter for a test case.
 */
public class InputSpec {
    private final String name;
    private final String type;
    private final Object value;
    private final List<String> constraints;
    private final String partition;

    public InputSpec(String name, String type, Object value,
                     List<String> constraints, String partition) {
        this.name = name;
        this.type = type;
        this.value = value;
        this.constraints = constraints != null ? new ArrayList<>(constraints) : new ArrayList<>();
        this.partition = partition;
    }

    public String getName() { return name; }
    public String getType() { return type; }
    public Object getValue() { return value; }
    public List<String> getConstraints() { return Collections.unmodifiableList(constraints); }
    public String getPartition() { return partition; }
}
