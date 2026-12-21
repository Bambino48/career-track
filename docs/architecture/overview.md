# Architecture Overview

## Status

Proposed architecture.

This document describes the intended architecture.
Application modules are not yet implemented.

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
