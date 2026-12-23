# Changelog

All notable changes to CareerTrack will be documented
in this file.

The format follows Keep a Changelog, and the project
intends to adhere to Semantic Versioning.

## [Unreleased]

### Added

- Initial Git repository.
- Repository formatting and encoding conventions.
- Git exclusion rules for generated files and local configuration.
- Professional repository identity configuration.
- Project README.
- Contribution guidelines.
- Development agent instructions.
- Security policy and security baseline.
- Initial architecture documentation.
- JVM technology stack architecture decision.
- Development roadmap containing 46 milestones.
- Development progress tracking.
- Backend coverage quality gate policy.
- Apache License 2.0.
- Public GitHub repository with verified signed commits.
- Spring Boot 4.2.1 backend foundation using Java 25 LTS.
- Maven Wrapper 3.3.4 with Maven 3.10.2.
- Maven distribution checksum verification.
- Maven Enforcer rules for Java and Maven versions.
- Development, test, and production configuration profiles.
- Versioned REST API status endpoint.
- Minimal Spring Boot Actuator health endpoint.
- Explicit Spring Security filter chain.
- Automated application context tests.
- Automated security configuration tests.
- Automated error configuration tests.
- REST controller and response contract tests.
- Real HTTP integration tests using an embedded server.
- Explicit Mockito instrumentation tests.
- Executable Spring Boot JAR packaging.
- Local backend acceptance with 59 successful tests.

### Security

- Initial secret exclusion rules.
- SSH commit signing configuration.
- SSH release tag signing configuration.
- Repository-specific allowed signers configuration.
- Security-by-design development requirements.
- Fail-closed quality gate requirements.
- Deny-by-default authorization policy.
- Explicit public endpoint allowlist.
- Disabled default generated security user.
- Disabled HTTP Basic and form login mechanisms.
- Enabled CSRF protection.
- Restricted Actuator endpoint exposure.
- Minimal public health information.
- Suppressed sensitive error response attributes.
- Security response headers.
- Cookie-only session tracking.
- HttpOnly and SameSite session cookie configuration.
- Secure session cookies in the production profile.
- Explicit production server address configuration.
- Disabled dynamic Java agent loading during tests.
- Explicit Mockito Java agent configuration.

### Fixed

- Replaced deprecated Spring Boot error configuration properties.
- Preserved HTTP 406 responses during internal error dispatch.
- Removed unnecessary public health group information.
- Replaced deprecated Jackson JSON node access methods in tests.
- Prevented implicit Mockito agent attachment during test execution.
