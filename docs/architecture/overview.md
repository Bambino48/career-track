# Architecture Overview

## Status

Architecture accepted for incremental implementation.

The initial backend foundation has been implemented
and locally validated.

The business modules, frontend, database integration,
and deployment infrastructure remain planned.

This document distinguishes implemented technical
capabilities from the target product architecture.
## Architectural Goals

CareerTrack is designed to provide:

- Maintainability.
- Security.
- Testability.
- Clear business boundaries.
- Reliable data management.
- Operational simplicity.
- Incremental scalability.

## Architecture Style

CareerTrack uses a modular monolith.

The application is deployed as a backend service
with internally separated business capabilities.

The frontend communicates with the backend
through a versioned REST API.

## System Context

```mermaid
flowchart LR
    JobSeeker[Job Seeker]
    CareerTrack[CareerTrack Platform]

    JobSeeker -->|Manage professional opportunities| CareerTrack
```

## Container Architecture

```mermaid
flowchart TB
    User[Web User]

    subgraph CareerTrack
        Frontend[Angular Frontend]
        Backend[Spring Boot REST API]
        Database[(PostgreSQL)]
    end

    User --> Frontend
    Frontend -->|HTTPS and JSON| Backend
    Backend -->|JDBC| Database
```

## Planned Repository Structure

```text
career-track/
├── backend/
├── frontend/
├── e2e/
├── infrastructure/
│   └── docker/
├── docs/
└── .github/
```

Directories will be introduced when required.

## Implemented Backend Foundation

The backend currently consists of four application classes
organized under the com.careertrack root package.

```text
backend/
├── .mvn/
│   └── wrapper/
│       └── maven-wrapper.properties
├── mvnw
├── mvnw.cmd
├── pom.xml
└── src/
    ├── main/
    │   ├── java/com/careertrack/
    │   │   ├── CareerTrackApiApplication.java
    │   │   ├── configuration/
    │   │   │   └── security/
    │   │   │       └── SecurityConfiguration.java
    │   │   └── shared/
    │   │       └── status/
    │   │           └── presentation/
    │   │               ├── ApiStatusController.java
    │   │               └── ApiStatusResponse.java
    │   └── resources/
    │       ├── application.yaml
    │       ├── application-dev.yaml
    │       └── application-prod.yaml
    └── test/
        ├── java/com/careertrack/
        └── resources/
            └── application-test.yaml
```

### Runtime Components

| Component | Responsibility |
| --- | --- |
| CareerTrackApiApplication | Application bootstrap |
| SecurityConfiguration | HTTP security policy |
| ApiStatusController | Public API status contract |
| ApiStatusResponse | Immutable status response representation |
| Spring Boot Actuator | Minimal application health information |
| Embedded Tomcat | Servlet-based HTTP runtime |

### Implemented Request Flow

```mermaid
flowchart TD
    Client[HTTP Client]
    Security[Spring Security Filter Chain]
    Dispatcher[Spring MVC Dispatcher]
    Status[API Status Controller]
    Health[Actuator Health]
    Error[Internal Error Handling]
    Denied[Access Denied]

    Client --> Security
    Security -->|Approved public request| Dispatcher
    Security -->|Denied request| Denied
    Dispatcher --> Status
    Dispatcher --> Health
    Dispatcher -->|Internal error| Error
```

The backend uses an explicit public endpoint allowlist.

External requests outside the allowlist are denied.

Internal ERROR dispatches are permitted to preserve
appropriate HTTP error handling. Direct external access
to the error endpoint remains denied.

### Technical API Contract

Reference: CAREERTRACK-API-001.

| Property | Value |
| --- | --- |
| Endpoint | `/api/v1/status` |
| Public methods | GET and HEAD |
| Response media type | application/json |
| API version | v1 |
| Authentication | Not required |

The endpoint exposes application identity and API availability.

It does not establish database readiness, dependency
availability, or production deployment readiness.

### Configuration Architecture

Configuration is organized into common and
environment-specific profiles.

| Configuration | Responsibility |
| --- | --- |
| application.yaml | Common application settings |
| application-dev.yaml | Local development settings |
| application-test.yaml | Automated test settings |
| application-prod.yaml | Production-oriented settings |

Production server address configuration is externalized.

The test configuration is excluded from the executable
application artifact.

### Current Architectural Boundaries

The initial backend does not require a persistence layer.

No artificial domain, application, repository, or service
abstraction is introduced for the technical status endpoint.

Business modules will be introduced incrementally when
their functional requirements justify the corresponding
architectural components.

## Planned Business Modules

| Module       | Responsibility                        |
| ------------ | ------------------------------------- |
| Identity     | Authentication and account management |
| Profile      | User profile and preferences          |
| Company      | Company information                   |
| Opportunity  | Professional opportunities            |
| Application  | Job application lifecycle             |
| Interview    | Interview scheduling                  |
| Contact      | Recruiter and professional contacts   |
| Document     | Secure document management            |
| Activity     | Notes and application history         |
| Notification | Reminders and notifications           |
| Analytics    | Dashboard and recruitment statistics  |

Module boundaries may be refined during domain modeling.

## Backend Module Structure

A business module may contain:

```text
module/
├── domain/
├── application/
├── infrastructure/
└── presentation/
```

### Domain

Contains business concepts, invariants, and rules.

### Application

Coordinates use cases and business operations.

### Infrastructure

Implements persistence and external integrations.

### Presentation

Exposes application capabilities through REST endpoints.

Simple modules should not introduce unnecessary layers
or interfaces without a clear architectural benefit.

## Frontend Architecture

The Angular frontend will be organized around
business features and reusable shared capabilities.

Frontend responsibilities include:

- User interface rendering.
- Client-side form validation.
- Navigation.
- API communication.
- Accessible user interactions.
- Loading and error states.

Business authorization remains a backend responsibility.

## Data Architecture

PostgreSQL is the planned primary data store.

Flyway will manage version-controlled database migrations.

Data integrity will be enforced through application
validation, transactional boundaries, and database constraints.

## Security Architecture

Authentication and authorization will be implemented
using Spring Security.

Protected resources must be accessible only to authorized
users with appropriate ownership or permissions.

Frontend access controls are not a replacement
for backend authorization.

The initial HTTP security policy is implemented through
a dedicated SecurityFilterChain.

Reference: CAREERTRACK-SEC-001.

Authentication mechanisms and resource ownership checks
will be introduced during the identity and authorization
milestones.

The current public endpoint allowlist does not imply
that business resources are publicly accessible.

## API Architecture

The REST API will use:

- Explicit request and response contracts.
- Server-side input validation.
- Consistent error responses.
- Appropriate HTTP status codes.
- Resource-level authorization.
- Pagination for collection endpoints.
- OpenAPI documentation.

## Deployment Architecture

The initial deployment strategy uses containerized services.

```mermaid
flowchart TB
    Client[Browser]
    Gateway[HTTPS Entry Point]
    Frontend[Frontend Container]
    Backend[Backend Container]
    Database[(PostgreSQL)]

    Client --> Gateway
    Gateway --> Frontend
    Gateway --> Backend
    Backend --> Database
```

Production hosting and network configuration
will be selected during deployment planning.

## Architectural Decisions

Significant decisions are recorded in docs/decisions/.

## Evolution Strategy

The architecture should evolve based on measured needs.

Caching, asynchronous processing, external storage,
and service extraction will be introduced only
when justified by functional or operational requirements.
