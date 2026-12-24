# java-101

[![Gradle Tests](https://github.com/bigois/java-101/actions/workflows/ci.yml/badge.svg?branch=main&event=push)](https://github.com/bigois/java-101/actions/workflows/ci.yml?query=branch%3Amain)

This is a study project where I collect practical examples of language features and ecosystem libraries, from basics to more advanced topics, as I learn (or review) each subject.

It's not an application with a single purpose — it's a living repository, meant to keep growing with new packages and examples over time.

## Purpose

Serves as a personal study reference, with no fixed roadmap — new topics and refactors get added as learning progresses.

## Stack

- Java 21
- Gradle 9.2.0, through the Gradle Wrapper
- Spring Boot, Spring MVC and Spring Data JPA
- H2, MySQL, PostgreSQL and SQL Server for persistence examples
- JUnit Jupiter, Mockito and Lombok
- Guava and Eclipse Collections
- JSON tooling: Gson, Jackson, org.json and JSON Schema Validator
- Apache POI for spreadsheet examples
- OpenAI Java SDK

## Structure

- [`docs/`](docs) contains project documentation, including the [Java coding standards](docs/CODING-STANDARDS.md).
- `output/` contains local example files and generated reports and is ignored by Git.

### Gradle modules

- [`app/`](app) contains the Java and Spring examples. Its main sources are under [`app/src/main/java/br/com/bigois/`](app/src/main/java/br/com/bigois), and its tests are under [`app/src/test/java/`](app/src/test/java).
- [`organacode/`](organacode) provides the library used in the JPMS example.
- [`jpms-example/`](jpms-example) consumes that library and demonstrates how module exports control access. See the [JPMS example guide](jpms-example/README.md).

The [`gradle/`](gradle) directory contains the version catalog and Gradle Wrapper files. [`.github/workflows/`](.github/workflows) contains the test workflow.

### Topics in `app`

- **interfaces** — interfaces and functional programming
- **streams** — data processing with the Stream API
- **optional** — optional values with `Optional`
- **comparable** — object comparison and sorting
- **consumer** — actions and callbacks with `Consumer`
- **designpatterns** - Chain of Responsibility, Command and Strategy
- **exception** — exception handling
- **autocloseable** — resource management with `AutoCloseable`
- **methodreference** — method references
- **polymorphism** — object-oriented polymorphism
- **mapper** — object mapping
- **mockitoinject** — testing services and controllers with Mockito
- **io** — input and output operations
- **scanner** — console input
- [`app/src/main/java/br/com/bigois/sealedtypes/`](app/src/main/java/br/com/bigois/sealedtypes) — sealed types and pattern matching with `instanceof` and `switch`
- **httprequest** — HTTP communication
- **jsonschema** — JSON validation
- **openai** — OpenAI API integration
- **jpa** — persistence with JDBC, JPA, Hibernate and Spring Data JPA
  - [`app/src/main/java/br/com/bigois/jpa/orderintegrity/`](app/src/main/java/br/com/bigois/jpa/orderintegrity) demonstrates a named unique constraint and duplicate-order exception translation.
  - [`app/src/test/java/br/com/bigois/jpa/orderintegrity/`](app/src/test/java/br/com/bigois/jpa/orderintegrity) verifies constraint violations against H2.
- **staticfactory** — object creation with static factory methods
- **switchexpressions** — value-returning switch expressions
- **textblocks** — multiline string literals
- **typeinference** — local variable type inference with `var`
- **web** — web development with Spring Boot

## Running it

### Prerequisites

Use JDK 21 with `JAVA_HOME` pointing to its installation directory. The test suite runs without external services or API credentials.

Examples that connect to external services may require additional setup:

- A running database and `DB_PASSWORD` for examples that use an external database
- `OMDB_API_KEY` for the [OMDb HTTP example](app/src/main/java/br/com/bigois/httprequest/README.md)
- `OPENAI_API_KEY` for the [OpenAI example](app/src/main/java/br/com/bigois/openai/README.md)

### Build and test

On Windows:

```powershell
.\gradlew.bat classes
.\gradlew.bat test
```

On macOS or Linux:

```bash
bash ./gradlew classes
bash ./gradlew test
```

Use `:app:test` in place of `test` to run only the `app` module's tests. To view its local HTML test report, open `app/build/reports/tests/test/index.html` after running the tests.

Individual examples can be run from their `main` methods in an IDE.

### Continuous integration

[Gradle Tests](https://github.com/bigois/java-101/actions/workflows/ci.yml?query=branch%3Amain) runs the Gradle test suite on every push to `main`. Open a workflow run to see the counts for passed, failed and skipped tests on the **Summary** tab. To inspect individual tests, download `gradle-test-reports` under **Artifacts**, extract the ZIP and open `app/build/reports/tests/test/index.html`.

## License

This project is licensed under the [MIT License](https://github.com/bigois/java-101/blob/main/LICENSE).
