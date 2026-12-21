# Contributing to CareerTrack

Thank you for your interest in contributing to CareerTrack.

## Development Principles

Contributions should prioritize:

- Correctness.
- Security.
- Readability.
- Maintainability.
- Testability.
- Reproducibility.
- Accessibility.
- Clear technical documentation.

Avoid unnecessary complexity and unrelated changes.

## Development Workflow

1. Synchronize the local main branch.
2. Create a dedicated branch.
3. Implement a focused change.
4. Add or update relevant tests.
5. Execute applicable quality checks.
6. Update documentation when necessary.
7. Create a signed commit.
8. Open a pull request.
9. Resolve review findings and CI failures.
10. Merge after all required checks pass.

This workflow applies once remote repository
and continuous integration foundations are established.

## Branch Naming

Use descriptive branch names:

```text
feat/application-management
fix/resource-authorization
test/application-service
docs/architecture
refactor/domain-model
ci/build-validation
chore/dependency-update
```

## Commit Messages

Follow Conventional Commits.

```text
feat: add application tracking
fix: enforce resource ownership
test: cover invalid status transitions
docs: update architecture documentation
refactor: simplify application service
ci: configure automated tests
chore: update dependencies
```

Commits should be focused, descriptive, and signed.

## Code Standards

- Follow repository EditorConfig rules.
- Use meaningful names.
- Keep responsibilities explicit.
- Avoid unnecessary dependencies.
- Validate external input.
- Handle errors consistently.
- Never expose secrets in source code or logs.

## Testing Requirements

Every functional change should include appropriate tests.

Depending on the change, these may include:

- Unit tests.
- Integration tests.
- API tests.
- Security tests.
- Frontend component tests.
- End-to-end tests.

Tests must not depend on production credentials
or production personal data.

## Quality Gates

Backend coverage requirements are defined by
CAREERTRACK-QG-001 in AGENTS.md.

Do not bypass, disable, or weaken required quality checks.

## Pull Requests

Pull requests should describe:

- The problem being addressed.
- The implemented solution.
- Relevant architectural decisions.
- Security considerations.
- Tests executed.
- Known limitations.

All applicable automated checks must pass before merging.

## Security Issues

Do not disclose sensitive vulnerability details
in public issues.

Follow the instructions in SECURITY.md.

## Documentation

Update relevant documentation when behavior,
configuration, architecture, or security requirements change.

## License

Contributions are provided under the project's
Apache License 2.0.

See [LICENSE](LICENSE) for the applicable license terms.
