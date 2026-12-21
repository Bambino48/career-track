# CareerTrack

Professional Job Application Management Platform.

CareerTrack is a full-stack web application designed to help
job seekers organize, monitor, and analyze their professional
opportunities throughout the recruitment process.

## Project Status

CareerTrack is under active development.

The current milestone focuses on repository foundations,
architecture, and development environment preparation.

Features described in this document represent the planned
product scope unless explicitly marked as implemented.

## Product Objectives

- Centralize job applications and professional opportunities.
- Track recruitment stages and application history.
- Organize companies, recruiters, and interviews.
- Manage follow-up activities and reminders.
- Provide actionable recruitment analytics.
- Protect personal and professional information.
- Deliver a maintainable and accessible user experience.

## Planned Features

| Feature | Status |
| --- | --- |
| User registration and authentication | Planned |
| User profile management | Planned |
| Company management | Planned |
| Job opportunity management | Planned |
| Application tracking | Planned |
| Recruitment Kanban pipeline | Planned |
| Interview scheduling | Planned |
| Recruiter contact management | Planned |
| Secure document management | Planned |
| Notes and activity history | Planned |
| Reminders and notifications | Planned |
| Analytics dashboard | Planned |
| Search and filtering | Planned |
| CSV export | Planned |
| Personal data management | Planned |

## Technology Stack

### Backend

- Java 25 LTS.
- Eclipse Temurin.
- Spring Boot 4.2.1 (initial target).
- Spring Security.
- Spring Data JPA.
- Jakarta Validation.
- PostgreSQL.
- Flyway.
- Maven Wrapper.
- OpenAPI.

### Frontend

- Angular.
- TypeScript.
- Angular Material.
- Angular Signals.
- RxJS.

### Testing

- JUnit.
- Mockito.
- Testcontainers.
- JaCoCo.
- Angular-compatible testing tools.
- Playwright.

### Infrastructure and Delivery

- Docker.
- Docker Compose.
- GitHub Actions.
- Dependabot.

Exact technology versions and compatibility will be validated
during the corresponding implementation milestones.

## Architecture

CareerTrack follows a modular monolith architecture.

```mermaid
flowchart LR
    User[Job Seeker]
    Frontend[Angular Frontend]
    Backend[Spring Boot Backend]
    Database[(PostgreSQL)]

    User --> Frontend
    Frontend -->|REST API| Backend
    Backend --> Database
```

The backend will be organized around business capabilities,
with explicit module boundaries and separation of concerns.

See [Architecture Overview](docs/architecture/overview.md).

## Security

Security is a core architectural requirement.

The project follows security-by-design principles,
including server-side validation, least privilege,
secure authentication, resource ownership verification,
and protection of sensitive information.

See:

- [Security Policy](SECURITY.md).
- [Security Baseline](docs/security/security-baseline.md).

## Quality Standards

The project targets:

- Reproducible builds.
- Automated unit and integration tests.
- Blocking quality gates.
- Static code analysis.
- Dependency vulnerability management.
- Secure configuration management.
- Signed Git commits and release tags.
- Continuous integration.
- Maintainable technical documentation.

### Backend Coverage Policy

Reference: CAREERTRACK-QG-001.

| Metric | Minimum | Target |
| --- | --- | --- |
| Instruction coverage | 95% | 100% |
| Line coverage | 95% | 100% |
| Branch coverage | 90% | 100% |

Quality gate implementation is scheduled for milestone 08.

Coverage thresholds do not replace meaningful behavioral,
integration, and security testing.

## Development Setup

Application setup instructions will be added after
backend and frontend initialization.

### Initial Development Requirements

- Java 25 LTS.
- Git.
- GitHub CLI.
- Node.js compatible with the selected Angular version.
- Docker and Docker Compose.

## Documentation

- [Architecture Overview](docs/architecture/overview.md).
- [Architecture Decisions](docs/decisions/).
- [Security Baseline](docs/security/security-baseline.md).
- [Development Roadmap](docs/learning/ROADMAP.md).
- [Development Progress](docs/learning/PROGRESS.md).
- [Contribution Guidelines](CONTRIBUTING.md).
- [Agent Instructions](AGENTS.md).
- [Changelog](CHANGELOG.md).

## Author

Ibrahim Bamba

GitHub: Bambino48

## License

CareerTrack is licensed under the Apache License, Version 2.0.

SPDX-License-Identifier: Apache-2.0

See [LICENSE](LICENSE) for the complete license text.
