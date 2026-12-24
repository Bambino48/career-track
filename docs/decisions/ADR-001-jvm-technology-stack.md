# ADR-001: JVM Technology Stack

## Status

Accepted.

Initial backend technology compatibility validated
on 2026-12-23.

Full-stack compatibility, binary reproducibility,
and continuous integration validation remain pending.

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

Spring Boot 4.2.1 has been successfully resolved,
compiled, tested, and executed with Java 25 LTS.

The initial backend build uses Maven Wrapper 3.3.4
and Apache Maven 3.10.2.

PostgreSQL and Flyway compatibility will be validated
during milestone 07.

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

| Criterion | Status |
| --- | --- |
| Maven execution using Java 25 | VALIDATED |
| Spring Boot dependency resolution | VALIDATED |
| Backend compilation | VALIDATED |
| Automated tests | VALIDATED |
| Executable application packaging | VALIDATED |
| Application startup | VALIDATED |
| Real HTTP integration | VALIDATED |
| Maven Wrapper execution | VALIDATED |
| Maven distribution checksum enforcement | VALIDATED |
| Unsupported Maven version rejection | VALIDATED |
| Binary build reproducibility | PENDING |
| Continuous integration Java baseline | PENDING |
| Database integration compatibility | PENDING |

## Validated Technology Versions

| Component | Version |
| --- | --- |
| Eclipse Temurin | 25.0.5.1 |
| Spring Boot | 4.2.1 |
| Spring Framework | 7.1.1 |
| Apache Tomcat | 11.0.30 |
| Maven Wrapper | 3.3.4 |
| Apache Maven | 3.10.2 |
| Maven Enforcer Plugin | 3.6.3 |
| Maven Compiler Plugin | 3.16.0 |
| Maven Surefire Plugin | 3.6.1 |
| Maven Dependency Plugin | 3.11.0 |
| Mockito | 5.24.0 |

## Validation Evidence

Validation date: 2026-12-23.

The initial backend completed a clean Maven verification
with 59 successful automated tests.

The build produced an executable Spring Boot JAR.

The application was successfully executed using the
development and production configuration profiles.

The Maven distribution checksum and build environment
constraints were validated.

These results establish compatibility for the initial
backend scope. They do not establish complete application
or production readiness.

## Reassessment

Reassess the technology baseline when security,
compatibility, support, or operational requirements justify it.

Significant changes require an updated architecture decision.
