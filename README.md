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

## Project Status

CareerTrack is under active development.

The repository foundations and remote GitHub repository
have been established.

The initial Spring Boot backend has been implemented
and has passed local technical acceptance.

| Component | Status |
| --- | --- |
| Repository foundations | Completed |
| GitHub repository | Published |
| Spring Boot backend | Implemented and locally validated |
| Backend integration | Pending merge |
| Angular frontend | Planned |
| PostgreSQL integration | Planned |
| Database migrations | Planned |
| Continuous integration | Planned |
| Business features | Planned |

The current backend provides a secure technical foundation.
It does not yet implement user authentication, persistence,
or job application management.

Features described in this document represent the planned
product scope unless explicitly marked as implemented.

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

| Technology | Version or selection | Status |
| --- | --- | --- |
| Java | 25 LTS | Validated |
| Eclipse Temurin | 25.0.5.1 | Validated |
| Spring Boot | 4.2.1 | Validated |
| Spring Framework | 7.1.1 | Validated |
| Apache Tomcat | 11.0.30 | Validated |
| Maven Wrapper | 3.3.4 | Validated |
| Apache Maven | 3.10.2 | Validated |
| Spring MVC | Spring Boot managed | Implemented |
| Spring Security | Spring Boot managed | Implemented |
| Jakarta Validation | Spring Boot managed | Available |
| Spring Boot Actuator | Spring Boot managed | Implemented |
| Spring Data JPA | Pending selection validation | Planned |
| PostgreSQL | Pending selection validation | Planned |
| Flyway | Pending selection validation | Planned |
| OpenAPI | Pending selection validation | Planned |

Dependency versions managed by Spring Boot are inherited
from its dependency management configuration unless an
explicit override is justified.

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

### Backend Requirements

- Java 25 LTS, preferably Eclipse Temurin.
- Git.
- GitHub CLI for repository workflows.
- Network access to resolve Maven dependencies during
  the initial build.

A globally installed Maven distribution is not required.

The project uses Maven Wrapper to select the approved
Maven version.

### Verify the Java Environment

```shell
java --version
javac --version
```

The backend requires Java 25.

Ensure that JAVA_HOME points to a Java 25 JDK before
executing Maven Wrapper.

### Build and Test the Backend

From the repository root, enter the backend directory.

```shell
cd backend
```

Windows PowerShell:

```powershell
.\mvnw.cmd --batch-mode --no-transfer-progress clean verify
```

Linux and macOS:

```shell
./mvnw --batch-mode --no-transfer-progress clean verify
```

The build produces an executable Spring Boot JAR under
the backend target directory.

### Run the Backend

Windows PowerShell:

```powershell
java -jar target/career-track-api-0.1.0-SNAPSHOT.jar --spring.profiles.active=dev
```

Linux and macOS:

```shell
java -jar target/career-track-api-0.1.0-SNAPSHOT.jar --spring.profiles.active=dev
```

The development profile binds to the loopback interface
and uses port 8080 by default.

### Available Endpoints

| Method | Endpoint | Access |
| --- | --- | --- |
| GET | `/api/v1/status` | Public |
| HEAD | `/api/v1/status` | Public |
| GET | `/actuator/health` | Public |
| HEAD | `/actuator/health` | Public |

All other external requests are denied by default.

The API status endpoint returns:

```json
{
  "application": "CareerTrack",
  "status": "AVAILABLE",
  "apiVersion": "v1"
}
```

The health endpoint returns minimal health information:

```json
{
  "status": "UP"
}
```

The API status endpoint is not a dependency readiness check.

### Application Profiles

| Profile | Purpose |
| --- | --- |
| dev | Local development |
| test | Automated testing |
| prod | Production-oriented configuration |

The production profile requires explicit server address
configuration and enables secure session cookies.

Production deployment requires additional infrastructure
and security validation.

### Backend Validation

Local backend acceptance on 2026-12-23:

| Indicator | Result |
| --- | --- |
| Automated tests | 59 |
| Successful tests | 59 |
| Failures | 0 |
| Errors | 0 |
| Skipped tests | 0 |
| Deprecation warnings | 0 |
| Build acceptance checks | 10/10 |

Test success rate is not equivalent to code coverage.

JaCoCo coverage measurement and blocking quality gates
are scheduled for milestone 08.

### Future Development Requirements

The following tools will be required during subsequent
implementation milestones:

- Node.js compatible with the selected Angular version.
- npm.
- Docker and Docker Compose.
- PostgreSQL development infrastructure.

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
