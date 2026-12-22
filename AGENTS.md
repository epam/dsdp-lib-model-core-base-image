# AGENTS.md — model-core

## Project Overview

**model-core** is a Java 25 / Spring Boot 4.1.x library that contains common domain model classes
(DTOs, utilities) needed by registry microservices. It is a reusable Maven dependency providing
shared data structures for serialization/deserialization, geometry utilities, search utilities,
and XML adapters.

This is a **pure library project** with no database access, no REST endpoints, no services, and no
Spring application context. It provides immutable domain models, DTOs, and utility classes only.
It is delivered as a Docker image with all dependencies included.

---

## Build Commands

```bash
# Compile and run unit tests (fast):
mvn clean install

# Build without any tests:
mvn clean install -DskipTests

# Code coverage report:
mvn clean test jacoco:report
# Report: target/site/jacoco/index.html
```

---

## Test Commands

### Unit Tests (`*Test.java` under `src/test/java`)

Processed by **maven-surefire-plugin**.

```bash
# Run all unit tests:
mvn test

# Run a single test class:
mvn test -Dtest=CharactersEscapeXmlAdapterTest

# Run a single test method:
mvn test -Dtest="CharactersEscapeXmlAdapterTest#shouldEscapeSpecialCharacters"

# Run tests matching a pattern:
mvn test -Dtest="*XmlAdapter*"
```

### Code Coverage

**Excluded from code coverage requirements:**
- `**/dto/**` — Data transfer objects
- `**/geometry/**` — Geometry utilities
- `**/search/**` — Search utilities  
- `**/file/**` — File handling utilities

Minimum coverage threshold: **80%** (enforced by jacoco-maven-plugin)

## Code Style Guidelines

### Language & Tooling

- **Java 25** — use modern features (records for value objects, sealed classes where appropriate,
  text blocks for multi-line strings).
- **Spring Boot 4.1.x** — dependency management only (no Spring Bean context).
- **No Database** — pure domain model library; use Jackson, Jakarta validation, Guava utilities.

### Naming Conventions

| Element | Style | Example |
|---|---|---|
| Classes/Interfaces | `PascalCase` | `FileResponseDto` |
| Methods/fields | `camelCase` | `getFileName` |
| Constants | `UPPER_SNAKE_CASE` | `MAX_FILE_SIZE` |
| Packages | `lowercase.dotted` | `com.epam.digital.data.platform.model.core` |
| Unit test class | suffix `Test` | `CharactersEscapeXmlAdapterTest` |

### Package Structure

Base package: `com.epam.digital.data.platform.model.core`

```
dto/             — Data transfer objects (Request, Response, SecurityContext, File, EntityId, etc.)
geometry/        — Geometry utilities (Point, Polygon, Line, Dot, Geometry)
search/          — Search utilities (SearchConditionPage)
file/            — File handling utilities (FileResponseDto)
xmladapter/      — XML adapters (CharactersEscapeXmlAdapter, LocalDate*, LocalTime*, LocalDateTime*)
```

This is a **library project with no controllers, services, or repositories** - pure domain models and utilities.

### Imports

1. Project-local classes (`com.epam.digital.*`)
2. External library classes (Jackson, Jakarta, Guava, etc.)
3. JDK classes (`java.*`, `jakarta.*`)
4. Static imports last (test files: `Assertions.*`, etc.)

Avoid wildcard imports.

---

## Testing Conventions

### Unit Tests

Tests verify XML adapter functionality and utility behavior in isolation.

```java
@ExtendWith(MockitoExtension.class)
class CharactersEscapeXmlAdapterTest {
  private CharactersEscapeXmlAdapter adapter;
  
  @BeforeEach
  void setUp() {
    adapter = new CharactersEscapeXmlAdapter();
  }
  
  @Test
  void shouldEscapeSpecialCharacters() {
    var input = "<>&\"'";
    var result = adapter.marshal(input);
    
    assertThat(result).isNotNull();
    assertThat(result).contains("&lt;");
  }
}
```

- Use `@ExtendWith(MockitoExtension.class)` for tests that require mocking.
- Assert with `assertThat(…)` (AssertJ).
- Use descriptive test names (e.g., `shouldEscapeSpecialCharacters()`).
- One behavior per test.

---

## Notes

- This is a **library project** — it is meant to be imported as a Maven dependency by other
  microservices, not run as a standalone application.
- All model classes, DTOs, and utilities are exported via Maven to facilitate code reuse across
  the registry ecosystem.
- The Docker image delivery allows consumers to use the library without managing Maven dependencies
  directly (if deployed in containerized environments).