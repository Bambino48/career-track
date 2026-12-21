# CareerTrack Agent Instructions

## Project Mission

Build a secure, maintainable, and production-oriented
job application management platform.

## Technology Baseline

- Java 25 LTS.
- Eclipse Temurin.
- Spring Boot 4.2.1 initial target.
- Angular and TypeScript.
- PostgreSQL.
- Maven Wrapper.
- Docker and Docker Compose.

Use stable and compatible dependency versions.

Do not introduce preview, snapshot, alpha, beta,
or release candidate dependencies into production code.

Verify dependency availability and compatibility
before adopting exact versions.

## Architecture

Use a modular monolith organized around business capabilities.

Maintain explicit boundaries between domain,
application, infrastructure, and presentation responsibilities
where appropriate.

Avoid unnecessary abstractions and premature microservices.

Apply SOLID, DRY, and KISS where appropriate.

## Development Workflow

Before making changes:

1. Read relevant project documentation.
2. Inspect existing implementation and tests.
3. Identify the requested scope.
4. Preserve validated behavior.
5. Identify relevant security requirements.

During implementation:

- Make focused changes.
- Follow existing conventions.
- Avoid unrelated refactoring.
- Add appropriate automated tests.
- Keep documentation synchronized.
- Explain significant architectural decisions.

## Security Requirements

- Never commit secrets or private credentials.
- Never expose sensitive information in logs.
- Validate untrusted input on the server.
- Enforce authorization for protected resources.
- Verify resource ownership.
- Use secure defaults.
- Avoid weakening existing security controls.
- Do not disable security checks to make tests pass.

## Testing Requirements

Functional changes require appropriate automated tests.

Cover normal behavior, invalid input, boundary conditions,
authorization failures, and relevant regression scenarios.

Never report a test as successful without execution evidence.

## Quality Gate Policy

Reference: CAREERTRACK-QG-001.

### Backend Coverage Thresholds

| Metric | Minimum | Target |
| --- | --- | --- |
| Instruction coverage | 95% | 100% |
| Line coverage | 95% | 100% |
| Branch coverage | 90% | 100% |

### Enforcement Requirements

- Quality gates must be blocking.
- Quality gates must fail closed.
- Missing coverage evidence must cause build failure.
- Invalid coverage evidence must cause build failure.
- Stale coverage evidence must not be accepted.
- Coverage thresholds must not be lowered to bypass failures.
- Coverage exclusions require explicit justification and approval.
- Tests must prioritize meaningful behavioral assertions.
- Coverage alone does not demonstrate software correctness.

### Frontend Quality Gates

Frontend coverage thresholds and quality checks
will be defined during frontend initialization.

### Continuous Integration

All applicable quality gates must pass before merging
changes into the main branch.

Implementation of this policy is scheduled for milestone 08.

## Git Requirements

- Use focused commits.
- Follow Conventional Commits.
- Preserve signed commit requirements.
- Do not rewrite published history without authorization.
- Do not force-push without explicit authorization.
- Do not bypass required quality gates.
- Do not commit or push without user authorization.

## Documentation Requirements

Maintain:

- README.md.
- CHANGELOG.md.
- Architecture documentation.
- Architecture decision records.
- Security documentation.
- Development progress records.

## Collaboration Model

The developer executes commands and validates results.

The assistant provides complete implementation guidance,
technical explanations, tests, and targeted corrections.

Do not modify files or execute external actions
without explicit authorization.

## Progress Management

- Follow the validated development roadmap.
- Preserve completed milestones.
- Avoid repeating validated work unnecessarily.
- Prefer coherent functional deliverables.
- Avoid redundant audits and excessive procedural overhead.
- Document significant technical decisions.
- Wait for developer validation before advancing.

## Completion Criteria

A task is complete only when:

- The requested implementation exists.
- Relevant tests have been executed successfully.
- Applicable security requirements are satisfied.
- Documentation reflects the actual implementation.
- Known limitations are documented.
- The developer has validated the result.
