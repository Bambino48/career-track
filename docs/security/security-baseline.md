# Security Baseline

## Status

Initial security requirements established.

The initial backend HTTP security controls have been
implemented and validated within the current technical scope.

Controls without implementation and validation evidence
remain planned requirements.

The application is not yet approved for production deployment.

## Implemented Backend Security Baseline

Reference: CAREERTRACK-SEC-001.

The initial backend uses an explicit Spring Security
filter chain with deny-by-default authorization.

### Public Endpoint Allowlist

| Method | Endpoint         |
| ------ | ---------------- |
| GET    | /api/v1/status   |
| HEAD   | /api/v1/status   |
| GET    | /actuator/health |
| HEAD   | /actuator/health |

All other external requests are denied.

Internal ERROR dispatches are permitted for correct
HTTP error handling.

Direct external access to the error endpoint remains denied.

The internal error dispatch authorization must be reviewed
when custom error handling is introduced.

### Implemented Security Controls

| Control                                  | Status                    |
| ---------------------------------------- | ------------------------- |
| Deny-by-default authorization            | VALIDATED                 |
| Public endpoint allowlist                | VALIDATED                 |
| Default generated security user disabled | VALIDATED                 |
| HTTP Basic authentication disabled       | VALIDATED                 |
| Default form login disabled              | VALIDATED                 |
| CSRF protection enabled                  | IMPLEMENTED               |
| Restricted Actuator exposure             | VALIDATED                 |
| Minimal public health response           | VALIDATED                 |
| Frame protection                         | VALIDATED                 |
| Content type protection                  | VALIDATED                 |
| Cache protection headers                 | VALIDATED                 |
| HSTS for secure requests                 | VALIDATED IN MOCK TESTS   |
| Sensitive error attributes suppressed    | VALIDATED IN TESTED SCOPE |
| Cookie-only session tracking             | CONFIGURED                |
| HttpOnly session cookies                 | CONFIGURED                |
| SameSite=Lax session cookies             | CONFIGURED                |
| Production Secure session cookies        | CONFIGURED                |
| Session timeout of 30 minutes            | CONFIGURED                |
| Explicit production server address       | CONFIGURED                |
| Missing address binding rejection        | VALIDATED IN ISOLATION    |

### Build and Test Security

- The Maven distribution version is pinned.
- The Maven distribution checksum is enforced.
- Java and Maven versions are enforced during the build.
- Mockito instrumentation is explicitly configured.
- Dynamic Java agent loading is disabled during tests.
- Test configuration is excluded from the application JAR.
- Generated application artifacts are excluded from Git.

### Known Limitations

The initial backend does not implement user registration,
authentication, account recovery, or resource ownership.

CSRF rejection tests currently operate alongside the
deny-by-default authorization policy. Dedicated CSRF
behavioral tests will be introduced with authenticated
state-changing operations.

Session creation has been observed on some denied
requests. Session lifecycle behavior will be reviewed
during the authentication milestone.

HTTPS infrastructure and real authenticated session
security remain to be validated.

Dependency vulnerability scanning and artifact provenance
are scheduled for subsequent implementation milestones.

The complete negative production startup test remains
pending.

No production readiness claim is made for the current
backend foundation.

## Security Objectives

CareerTrack must protect:

- User accounts.
- Personal information.
- Professional contact information.
- Job application records.
- Uploaded documents.
- Authentication credentials.
- Application availability.
- Data integrity.

## Trust Boundaries

The main trust boundaries include:

- Browser to frontend.
- Client to backend API.
- Backend to database.
- Backend to external services.
- Application to document storage.
- Development environment to CI/CD.
- CI/CD to production infrastructure.

## Initial Threat Model

| Threat                       | Required Mitigation                         |
| ---------------------------- | ------------------------------------------- |
| Account compromise           | Secure authentication and abuse protection  |
| Broken access control        | Server-side authorization                   |
| Unauthorized resource access | Resource ownership verification             |
| SQL injection                | Parameterized queries and safe persistence  |
| Cross-site scripting         | Output encoding and safe rendering          |
| Cross-site request forgery   | Appropriate CSRF protection                 |
| Credential exposure          | Secure secret management                    |
| Malicious file uploads       | File validation and storage isolation       |
| Sensitive data leakage       | Data minimization and safe logging          |
| Dependency compromise        | Dependency and supply-chain checks          |
| Resource exhaustion          | Request limits and abuse protection         |
| Data loss                    | Backup and recovery procedures              |
| CSV formula injection        | Safe spreadsheet-compatible export          |
| Server-side request forgery  | Restrict outbound requests where applicable |

## Authentication Requirements

- Use established authentication mechanisms.
- Store passwords using an approved adaptive password hash.
- Never store plaintext passwords.
- Protect authentication endpoints against abuse.
- Implement secure account recovery.
- Avoid unnecessary disclosure of account existence.
- Define secure credential and session lifecycle policies.

## Authorization Requirements

- Deny access by default.
- Enforce authorization on the backend.
- Verify ownership of protected resources.
- Do not trust client-provided ownership identifiers.
- Test unauthorized and cross-user access scenarios.

## Input Validation

- Treat external input as untrusted.
- Validate request payloads on the server.
- Enforce appropriate length and size limits.
- Validate business invariants.
- Use safe database access mechanisms.

## Session and Transport Security

- Require HTTPS in production.
- Use secure session or token handling.
- Apply appropriate cookie security attributes.
- Define restrictive CORS policies where required.
- Apply CSRF protection according to the authentication model.
- Define appropriate security response headers.

## Document Security

- Validate uploaded file types and sizes.
- Do not trust client-provided MIME types alone.
- Generate safe storage identifiers.
- Prevent path traversal.
- Prevent unauthorized downloads.
- Keep uploaded documents outside publicly executable paths.
- Define malware scanning requirements before production use.

## Data Protection

- Collect only necessary personal information.
- Restrict access to sensitive records.
- Avoid logging personal data unnecessarily.
- Define retention and deletion policies.
- Protect database backups.
- Use appropriate encryption mechanisms.
- Provide controlled personal data export and deletion.

## Secret Management

Secrets must never be committed to Git.

Production secrets must be supplied through
an appropriate secret management mechanism.

Example configuration files must contain placeholders only.

Git exclusion rules are not a substitute for secret scanning,
access control, or secure secret storage.

## Logging and Error Handling

- Do not expose stack traces to production clients.
- Never log passwords, access tokens, or private keys.
- Use consistent error responses.
- Record security-relevant events appropriately.
- Protect logs against unauthorized access.
- Prevent untrusted input from corrupting log structure.

## Dependency Security

- Use stable and supported dependencies.
- Pin build tool versions.
- Review dependency changes.
- Monitor known vulnerabilities.
- Generate dependency inventories when applicable.
- Prioritize remediation of significant security findings.

## CI/CD Security

- Apply least privilege to workflow permissions.
- Protect deployment credentials.
- Review third-party workflow dependencies.
- Prefer immutable references for external actions.
- Require applicable quality checks before merging.
- Preserve build and test evidence.

## Security Testing

Relevant security tests must accompany implementation.

Required scenarios include:

- Unauthenticated access.
- Unauthorized access.
- Cross-user resource access.
- Invalid input.
- Boundary conditions.
- Authentication abuse.
- Malicious document upload attempts.
- Sensitive information exposure.
- Unsafe CSV export content.

## Security References

The project will use relevant guidance from:

- OWASP Top 10.
- OWASP Application Security Verification Standard.
- OWASP API Security Top 10.
- OWASP Cheat Sheet Series.

## Production Readiness

Production deployment requires validation of applicable
security controls, operational procedures, dependency
risks, and data protection requirements.
