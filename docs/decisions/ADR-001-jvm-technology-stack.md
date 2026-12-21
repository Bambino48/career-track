# ADR-001: JVM Technology Stack

## Status

Accepted.

Technical compatibility validation remains pending.

## Date

2026-12-21

## Context

CareerTrack is a new full-stack application intended
to demonstrate modern professional software engineering
practices and remain maintainable throughout 2027 and beyond.

The backend requires a stable JVM platform,
a mature application framework, strong security support,
and reproducible development and deployment workflows.

## Decision

The initial backend technology baseline is:

| Component           | Selection         |
| ------------------- | ----------------- |
| Java                | Java 25 LTS       |
| JDK distribution    | Eclipse Temurin   |
| Framework           | Spring Boot 4.2.1 |
| Build tool          | Maven Wrapper     |
| Architecture        | Modular monolith  |
| Database            | PostgreSQL        |
| Database migrations | Flyway            |

The selected Spring Boot version is the initial target.

Dependency availability, support status, and compatibility
must be verified during backend initialization.

## Alternatives Considered

### Java 21 LTS

A mature and widely adopted enterprise Java version.

Not selected for this new project because Java 25 LTS
provides a more recent long-term support baseline.

### Non-LTS Java Versions

Provide access to newer language and runtime capabilities.

Not selected as the primary baseline because the project
prioritizes long-term maintenance and predictable upgrades.

### Spring Boot 3.x

An established framework generation.

Not selected as the initial target because the project
intends to adopt the newer stable Spring ecosystem,
subject to verified compatibility.

### Microservices

Not selected for the initial architecture because the
expected product scope does not justify distributed
system complexity.

## Consequences

### Positive

- Modern Java language capabilities.
- Long-term support baseline.
- Reproducible build configuration.
- Reduced operational complexity.
- Clear path for future framework upgrades.

### Trade-offs

- Compatibility must be verified for all required libraries.
- Some ecosystem components may require newer versions.
- Framework upgrades require regression testing.
- Developer environments must use the selected JDK.

## Version Management Policy

The project follows a Modern Stable First policy.

- Prefer stable and supported versions.
- Avoid experimental production dependencies.
- Pin build tool versions.
- Use Spring Boot dependency management where appropriate.
- Prioritize security updates.
- Validate upgrades with automated tests.
- Avoid unnecessary dependency version overrides.
- Do not adopt a new version solely because it is newer.

## Validation Criteria

The decision will be technically validated when:

- Maven runs using Java 25.
- Spring Boot dependencies resolve successfully.
- The backend compiles successfully.
- Initial automated tests pass.
- The application starts successfully.
- The build is reproducible through Maven Wrapper.
- Continuous integration uses the same Java baseline.

## Reassessment

Reassess the technology baseline when security,
compatibility, support, or operational requirements justify it.

Significant changes require an updated architecture decision.
