# Functional Test Case Automatic Generation Scheme

A comprehensive scheme for automatically generating functional test cases from requirements, specifications, and source code.

## Overview

This scheme provides a systematic approach to generate executable functional test cases through multiple strategies:

1. **Requirements-Driven Generation** - Derive test cases from requirement specifications
2. **Specification-Based Generation** - Generate from API specs (OpenAPI), interface contracts
3. **Model-Based Generation** - Use behavioral models, state machines, or flow graphs
4. **LLM-Assisted Generation** - Leverage AI for intelligent test scenario synthesis
5. **Hybrid Approach** - Combine multiple strategies for comprehensive coverage

## Architecture

```
┌─────────────────────────────────────────────────────────────────┐
│                    Input Sources                                  │
│  Requirements │ API Specs │ Source Code │ User Stories │ Models   │
└─────────────────────────────────────────────────────────────────┘
                                  │
                                  ▼
┌─────────────────────────────────────────────────────────────────┐
│                 Analysis & Extraction Layer                       │
│  Parser │ Requirements Analyzer │ Contract Extractor │ Code Scan  │
└─────────────────────────────────────────────────────────────────┘
                                  │
                                  ▼
┌─────────────────────────────────────────────────────────────────┐
│              Test Intent & Scenario Generator                     │
│  Scenario Synthesis │ Boundary Analysis │ Equivalence Partitioning │
└─────────────────────────────────────────────────────────────────┘
                                  │
                                  ▼
┌─────────────────────────────────────────────────────────────────┐
│                Test Case Renderer                                 │
│  Template Engine │ Code Generator │ Assertion Builder             │
└─────────────────────────────────────────────────────────────────┘
                                  │
                                  ▼
┌─────────────────────────────────────────────────────────────────┐
│              Executable Test Output                               │
│  JUnit │ pytest │ REST Assured │ Selenium │ Playwright           │
└─────────────────────────────────────────────────────────────────┘
```

## Key Components

| Component | Purpose |
|-----------|---------|
| **Input Adapters** | Parse requirements docs, OpenAPI specs, Java/code annotations |
| **Test Intent Extractor** | Identify test objectives, preconditions, expected outcomes |
| **Scenario Generator** | Apply equivalence partitioning, boundary value analysis, decision tables |
| **Assertion Builder** | Generate verification logic from expected behaviors |
| **Output Renderers** | Produce framework-specific executable tests |

## Design Principles

- **Traceability**: Each test case links back to source requirement/specification
- **Coverage Goals**: Target statement, branch, and requirement coverage
- **Maintainability**: Generated tests follow consistent patterns and naming
- **Human-in-Loop**: Support review and refinement before CI/CD integration

## Project Structure

```
├── docs/                    # Design and specification documents
├── core/                    # Core generation logic
│   ├── parser/             # Input parsing
│   ├── analyzer/           # Analysis and extraction
│   ├── generator/          # Test case generation
│   └── renderer/           # Output formatting
├── adapters/               # Source-specific adapters
└── examples/               # Usage examples
```

## Quick Start

```bash
mvn clean compile
mvn exec:java -Dexec.mainClass="com.functional.testgen.examples.OpenApiExample"
```

See [SCHEME.md](docs/SCHEME.md) for the full technical specification.

## Platform Ops Docs

- [平台职责说明书](docs/PLATFORM_RESPONSIBILITIES.md) — 各测试平台职责、边界、门禁与协作
- [RACI 矩阵](docs/RACI.md) — 建设 / 日常 / 门禁的职责分工

## License

See repository license file.
