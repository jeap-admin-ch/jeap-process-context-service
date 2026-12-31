# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.0.0/), and this project adheres
to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [31.3.0] - 2026-12-31

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 44.6.0 → 44.7.0 (minor)
- **systeminformation**: 6.5.1 → 6.6.1 (minor)
- **ng-mocks**: 14.18.7 → 14.19.0 (minor)

## [31.2.1] - 2026-12-31

### Fixed
- Stop the consumers of the template messages before the Kafka producers on shutdown, after the message being
  processed. A message processed during shutdown failed permanently because its internal event could not be sent on
  the closed producer.
- Report a message whose event could not be sent as a temporary failure (`EVENT_NOT_SENT`), so the Error Handling
  Service resubmits it.

## [31.2.0] - 2026-12-30

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 44.5.0 → 44.6.0 (minor)
- **systeminformation**: 6.5.0 → 6.5.1 (patch)

## [31.1.0] - 2026-12-30

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 44.1.0 → 44.5.0 (minor)
- **systeminformation**: 6.0.4 → 6.5.0 (minor)
- **ajv**: 8.20.0 → 8.21.0 (minor)
- **@typescript-eslint/parser**: 8.76.0 → 8.77.0 (minor)
- **@typescript-eslint/eslint-plugin**: 8.76.0 → 8.77.0 (minor)

## [31.0.0] - 2026-12-22

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 43.4.0 → 44.1.0 (major)
- **com.microsoft.playwright:playwright**: 1.66.0 → 1.66.1 (patch)
- **systeminformation**: 6.0.2 → 6.0.4 (patch)

## [30.5.0] - 2026-12-21

### Changed
- A process relation pattern can now be fed by several messages: the new property `sources` takes a list of
  `messageName`/`messageDataKey` entries as an alternative to the single `source`. All sources of a pattern create
  the same relation, so a relation to the same related process is created only once, whichever of the source
  messages arrive. `source` and `sources` are mutually exclusive; declaring both is a template validation error.
  Templates using `source` keep working unchanged.

## [30.4.0] - 2026-12-20

### Dependencies
- **com.microsoft.playwright:playwright**: 1.65.2 → 1.66.0 (minor)

## [30.3.0] - 2026-12-18

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 43.3.0 → 43.4.0 (minor)

## [30.2.0] - 2026-12-18

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 43.1.0 → 43.3.0 (minor)
- **@typescript-eslint/parser**: 8.75.0 → 8.76.0 (minor)
- **@typescript-eslint/eslint-plugin**: 8.75.0 → 8.76.0 (minor)

## [30.1.1] - 2026-12-17

### Dependencies
- **prettier**: 3.10.2 → 3.10.3 (patch)

## [30.1.0] - 2026-12-16

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 43.0.0 → 43.1.0 (minor)
- **@angular-devkit/build-angular**: 21.2.30 → 21.2.33 (patch)

## [30.0.0] - 2026-12-16

### Changed
- Migration `V1_0_56` creates the table `deferred_message_header`, which the transactional outbox (jeap-messaging-outbox 19.0.0) now requires.

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 42.7.0 → 43.0.0 (major)
- **systeminformation**: 5.33.33 → 6.0.2 (major)
- **eslint**: 10.16.0 → 10.17.0 (minor)

## [29.4.0] - 2026-12-13

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 42.6.1 → 42.7.0 (minor)
- **zone.js**: 0.16.3 → 0.16.4 (patch)
- **systeminformation**: 5.33.32 → 5.33.33 (patch)
- **qs**: 6.17.1 → 6.17.2 (patch)
- **@typescript-eslint/parser**: 8.74.0 → 8.75.0 (minor)
- **@typescript-eslint/eslint-plugin**: 8.74.0 → 8.75.0 (minor)
- **@quadrel-enterprise-ui/auth**: 21.2.0 → 21.3.1 (minor)

## [29.3.0] - 2026-12-11

### Security
- Fix CVE-2026-145564 in io.github.classgraph:classgraph (was 4.8.120 via software.amazon.glue:schema-registry-serde):
  the new parent manages classgraph 6.0.3.

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 42.5.0 → 42.6.1 (minor)

## [29.2.0] - 2026-12-09

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 42.2.0 → 42.5.0 (minor)
- **systeminformation**: 5.33.31 → 5.33.32 (patch)
- **ng-mocks**: 14.18.6 → 14.18.7 (patch)

## [29.1.0] - 2026-12-06

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 42.0.0 → 42.2.0 (minor)
- **com.microsoft.playwright:playwright**: 1.65.1 → 1.65.2 (patch)
- **systeminformation**: 5.33.30 → 5.33.31 (patch)
- **prettier**: 3.10.1 → 3.10.2 (patch)

## [29.0.0] - 2026-12-03

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.46.0 → 42.0.0 (major)

## [28.31.1] - 2026-12-03

### Changed
- Update transitive parse5 to 8.1.1 to fix SNYK-JS-PARSE5-22742152.

## [28.31.0] - 2026-12-02

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.45.1 → 41.46.0 (minor)
- **org.codehaus.mojo:build-helper-maven-plugin**: 3.8.0 → 3.9.0 (minor)
- **systeminformation**: 5.33.29 → 5.33.30 (patch)

## [28.30.0] - 2026-12-02

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.44.0 → 41.45.1 (minor)
- **systeminformation**: 5.33.26 → 5.33.29 (patch)
- **eslint**: 10.15.0 → 10.16.0 (minor)

## [28.29.0] - 2026-11-29

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.42.0 → 41.44.0 (minor)
- **systeminformation**: 5.33.23 → 5.33.26 (patch)
- **fast-uri**: 4.2.3 → 4.2.4 (patch)
- **@typescript-eslint/parser**: 8.73.0 → 8.74.0 (minor)
- **@typescript-eslint/eslint-plugin**: 8.73.0 → 8.74.0 (minor)

## [28.28.0] - 2026-11-26

### Added
- Plugin API: new startup callback `RelationListener.relationTypesDeclared(Set<RelationType>)`, invoked once before any
  message is consumed with the relation types declared by the relation patterns of all process templates (system ID,
  predicate, subject and object type, feature flag), regardless of the feature flag state. A listener can use it to
  validate the relation types; an exception aborts the startup.
- The method has a no-op default implementation, existing listeners are unaffected. `LoggingRelationListener` logs
  the declared relation types.

## [28.27.0] - 2026-11-25

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.41.0 → 41.42.0 (minor)

## [28.26.0] - 2026-11-22

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.39.0 → 41.41.0 (minor)
- **com.microsoft.playwright:playwright**: 1.65.0 → 1.65.1 (patch)
- **@typescript-eslint/parser**: 8.72.2 → 8.73.0 (minor)
- **@typescript-eslint/eslint-plugin**: 8.72.2 → 8.73.0 (minor)

## [28.25.1] - 2026-11-19

### Dependencies
- **@angular-devkit/build-angular**: 21.2.29 → 21.2.30 (patch)

## [28.25.0] - 2026-11-18

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.37.0 → 41.39.0 (minor)
- **systeminformation**: 5.33.20 → 5.33.23 (patch)
- **eslint**: 10.14.0 → 10.15.0 (minor)

## [28.24.0] - 2026-11-15

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.36.0 → 41.37.0 (minor)
- **org.codehaus.mojo:build-helper-maven-plugin**: 3.7.0 → 3.8.0 (minor)
- **com.microsoft.playwright:playwright**: 1.64.0 → 1.65.0 (minor)
- **systeminformation**: 5.33.19 → 5.33.20 (patch)
- **prettier**: 3.9.10 → 3.10.1 (minor)
- **@typescript-eslint/parser**: 8.72.1 → 8.72.2 (patch)
- **@typescript-eslint/eslint-plugin**: 8.72.1 → 8.72.2 (patch)
- **@analogjs/vite-plugin-angular**: 2.9.6 → 2.9.7 (patch)

## [28.23.0] - 2026-11-11

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.34.0 → 41.36.0 (minor)
- **ng-mocks**: 14.18.5 → 14.18.6 (patch)

## [28.22.0] - 2026-11-09

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.29.1 → 41.34.0 (minor)
- **com.google.guava:guava**: 33.7.2-jre → 33.8.0-jre (minor)
- **org.codehaus.mojo:build-helper-maven-plugin**: 3.6.2 → 3.7.0 (minor)

## [28.21.0] - 2026-11-06

### Changed

- Update Quadrel Auth to 21.2.0 and align the Angular 21 authentication dependencies without legacy peer resolution.

## [28.20.0] - 2026-11-01

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.29.0 → 41.29.1 (patch)
- **tslib**: 2.8.1 → 2.9.1 (minor)
- **systeminformation**: 5.33.18 → 5.33.19 (patch)
- **qs**: 6.17.0 → 6.17.1 (patch)
- **ng-mocks**: 14.18.4 → 14.18.5 (patch)
- **eslint**: 10.13.0 → 10.14.0 (minor)
- **@analogjs/vite-plugin-angular**: 2.9.2 → 2.9.5 (patch)

## [28.19.0] - 2026-10-28

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.27.0 → 41.29.0 (minor)
- **systeminformation**: 5.33.16 → 5.33.18 (patch)

## [28.18.1] - 2026-10-27

### Changed
- Leave the temporality of unclassified message-processing failures to the jEAP Messaging resolver instead of
  reporting them as permanent. With jEAP Messaging 19.23.0 or later, a database failover with the AWS Advanced JDBC
  Wrapper (`FailoverSuccessSQLException`, SQLState `08S02`) is therefore retried by the Error Handling Service instead
  of having to be resent manually. Unrecognized failures are still handled as permanent.
- Document the failure classification and why the `jeap-spring-boot-tx` failover retry does not apply to message
  processing.

## [28.18.0] - 2026-10-27

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.25.0 → 41.27.0 (minor), which brings jEAP Messaging 19.24.0

## [28.17.0] - 2026-10-27

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.23.0 → 41.25.0 (minor)
- **qs**: 6.16.1 → 6.17.0 (minor)
- **@typescript-eslint/parser**: 8.72.0 → 8.72.1 (patch)
- **@typescript-eslint/eslint-plugin**: 8.72.0 → 8.72.1 (patch)
- **@analogjs/vite-plugin-angular**: 2.9.1 → 2.9.2 (patch)

## [28.16.0] - 2026-10-21

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.21.0 → 41.23.0 (minor)
- **com.microsoft.playwright:playwright**: 1.63.0 → 1.64.0 (minor)
- **systeminformation**: 5.33.15 → 5.33.16 (patch)
- **fast-uri**: 4.2.2 → 4.2.3 (patch)
- **@typescript-eslint/parser**: 8.71.2 → 8.72.0 (minor)
- **@typescript-eslint/eslint-plugin**: 8.71.2 → 8.72.0 (minor)
- **@analogjs/vite-plugin-angular**: 2.8.1 → 2.9.1 (minor)

## [28.15.0] - 2026-10-21

### Changed
- Add `EmptySetMessageExtractor` as a no-op implementation of `MessageExtractor`.
- Support an optional `messageExtractor` in process-template message references to extract data from the whole message alongside payload and reference data.
- Add integration coverage for whole-message extraction, combined extractors, default behavior, uncorrelated messages and metadata-based process completion.

## [28.14.0] - 2026-10-18

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.20.0 → 41.21.0 (minor)
- **qs**: 6.16.0 → 6.16.1 (patch)
- **ng-mocks**: 14.18.1 → 14.18.4 (patch)
- **eslint**: 10.12.0 → 10.13.0 (minor)

## [28.13.0] - 2026-10-14

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.19.0 → 41.20.0 (minor)
- **@typescript-eslint/parser**: 8.71.1 → 8.71.2 (patch)
- **@typescript-eslint/eslint-plugin**: 8.71.1 → 8.71.2 (patch)
- **@analogjs/vite-plugin-angular**: 2.8.0 → 2.8.1 (patch)

## [28.12.1] - 2026-10-13

### Changed
- Consolidate service documentation, including architecture, domain models, diagrams and integration examples, and link shared guidance.

## [28.12.0] - 2026-10-12

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.18.1 → 41.19.0 (minor)

## [28.11.0] - 2026-10-11

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.17.1 → 41.18.1 (minor)
- **prettier**: 3.9.9 → 3.9.10 (patch)
- **fast-uri**: 4.2.1 → 4.2.2 (patch)

## [28.10.0] - 2026-10-07

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.14.0 → 41.17.1 (minor)
- **@typescript-eslint/parser**: 8.71.0 → 8.71.1 (patch)
- **@typescript-eslint/eslint-plugin**: 8.71.0 → 8.71.1 (patch)

## [28.9.0] - 2026-10-04

### Dependencies
- **eslint**: 10.11.0 → 10.12.0 (minor)

## [28.8.0] - 2026-10-02

### Dependencies
- **@analogjs/vite-plugin-angular**: 2.7.5 → 2.8.0 (minor)

## [28.7.0] - 2026-10-01

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.13.0 → 41.14.0 (minor)

## [28.6.0] - 2026-10-01

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.10.0 → 41.13.0 (minor)
- **com.google.guava:guava**: 33.7.1-jre → 33.7.2-jre (patch)
- **systeminformation**: 5.33.13 → 5.33.15 (patch)
- **@typescript-eslint/parser**: 8.70.1 → 8.71.0 (minor)
- **@typescript-eslint/eslint-plugin**: 8.70.1 → 8.71.0 (minor)

## [28.5.0] - 2026-09-27

### Changed
- Replaced the MinIO test container with RustFS in the S3 integration tests, as MinIO no longer publishes public
  container images.
- Pre-bundle all third-party modules used by the Cypress component tests to prevent flaky failures caused by Vite
  re-optimizing dependencies during a test run.

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.9.0 → 41.10.0 (minor)
- **@analogjs/vite-plugin-angular**: 2.7.2 → 2.7.5 (patch)

## [28.4.0] - 2026-09-23

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.7.0 → 41.9.0 (minor)
- **prettier**: 3.9.8 → 3.9.9 (patch)
- **@typescript-eslint/parser**: 8.70.0 → 8.70.1 (patch)
- **@typescript-eslint/eslint-plugin**: 8.70.0 → 8.70.1 (patch)

## [28.3.0] - 2026-09-20

### Dependencies
- **systeminformation**: 5.33.11 → 5.33.13 (patch)
- **prettier**: 3.9.7 → 3.9.8 (patch)
- **ng-mocks**: 14.18.0 → 14.18.1 (patch)
- **jest-environment-jsdom**: 30.5.1 → 30.5.2 (patch)
- **jest**: 30.5.1 → 30.5.2 (patch)
- **fast-uri**: 4.1.5 → 4.2.1 (minor)
- **eslint**: 10.10.0 → 10.11.0 (minor)

## [28.2.0] - 2026-09-17

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.5.1 → 41.7.0 (minor)

## [28.1.1] - 2026-09-17

### Removed
- Removed the `com.fasterxml.uuid:java-uuid-generator` version management and the `org.testcontainers:testcontainers-bom` import from the root pom: both are already managed identically by `jeap-internal-spring-boot-parent`.
- Removed the redundant `exec-maven-plugin.version` and `maven-plugin-plugin.version` properties: both repeat values the parent already sets, so the remaining `${...}` references resolve to the same versions from there.

## [28.1.0] - 2026-09-16

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.3.0 → 41.5.1 (minor)
- **systeminformation**: 5.33.10 → 5.33.11 (patch)
- **prettier**: 3.9.6 → 3.9.7 (patch)
- **ng-mocks**: 14.17.6 → 14.18.0 (minor)

## [28.0.0] - 2026-09-15

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 40.11.0 → 41.3.0 (major)
- **org.codehaus.mojo:exec-maven-plugin**: 3.6.3 → 3.6.4 (patch)
- **org.codehaus.mojo:build-helper-maven-plugin**: 3.6.1 → 3.6.2 (patch)
- **com.microsoft.playwright:playwright**: 1.62.0 → 1.63.0 (minor)
- **ng-mocks**: 14.17.5 → 14.17.6 (patch)
- **fast-uri**: 4.1.4 → 4.1.5 (patch)

## [27.5.0] - 2026-09-09

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 40.9.2 → 40.11.0 (minor)
- **org.apache.maven.plugins:maven-plugin-plugin**: 3.15.2 → 3.16.0 (minor)
- **systeminformation**: 5.33.8 → 5.33.10 (patch)
- **@typescript-eslint/parser**: 8.69.0 → 8.70.0 (minor)
- **@typescript-eslint/eslint-plugin**: 8.69.0 → 8.70.0 (minor)
- **@analogjs/vite-plugin-angular**: 2.7.1 → 2.7.2 (patch)

## [27.4.0] - 2026-09-06

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 40.8.0 → 40.9.2 (minor)
- **ng-mocks**: 14.17.3 → 14.17.5 (patch)
- **eslint**: 10.9.1 → 10.10.0 (minor)

## [27.3.1] - 2026-09-04

### Changed
- Include persisted relation UUIDs in process relation API responses for targeted relation republication.

## [27.3.0] - 2026-09-03

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 40.7.0 → 40.8.0 (minor)

## [27.2.0] - 2026-09-02

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 40.5.0 → 40.7.0 (minor)
- **zone.js**: 0.16.2 → 0.16.3 (patch)
- **systeminformation**: 5.33.5 → 5.33.8 (patch)
- **qs**: 6.15.3 → 6.16.0 (minor)
- **jest-environment-jsdom**: 30.5.0 → 30.5.1 (patch)
- **jest**: 30.5.0 → 30.5.1 (patch)
- **fast-uri**: 4.1.3 → 4.1.4 (patch)
- **@typescript-eslint/parser**: 8.68.0 → 8.69.0 (minor)
- **@typescript-eslint/eslint-plugin**: 8.68.0 → 8.69.0 (minor)

## [27.1.4] - 2026-09-02

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 40.2.0 → 40.5.0 (minor)
- **systeminformation**: 5.33.4 → 5.33.5 (patch)
- **jest-environment-jsdom**: 30.4.1 → 30.5.0 (minor)
- **jest**: 30.4.2 → 30.5.0 (minor)

### Changed
- Hold `@cypress/vite-dev-server` on 7.x in Renovate: 8.0.0 requires Vite 8 and Cypress 16, which only become
  available with the Angular 22.1 stack.

## [27.1.3] - 2026-08-28

### Added
- Document PCS maintenance jobs with canonical request, CSV, report, and OpenAPI examples.

## [27.1.2] - 2026-08-28

### Fixed
- Exclude both AWS SDK Apache HTTP clients when using the URL connection client.

## [27.1.1] - 2026-08-26

### Fixed
- Exclude the AWS SDK Apache 5 HTTP client when using the URL connection client.

## [27.1.0] - 2026-08-26

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 40.1.0 → 40.2.0 (minor)
- **systeminformation**: 5.33.1 → 5.33.4 (patch)
- **picomatch**: 4.0.5 → 4.0.7 (patch)
- **ng-mocks**: 14.17.2 → 14.17.3 (patch)
- **fast-uri**: 4.1.2 → 4.1.3 (patch)
- **eslint**: 10.8.1 → 10.9.1 (minor)
- **cypress**: 15.21.0 → 15.21.1 (patch)
- **@typescript-eslint/parser**: 8.67.0 → 8.68.0 (minor)
- **@typescript-eslint/eslint-plugin**: 8.67.0 → 8.68.0 (minor)
- **@analogjs/vite-plugin-angular**: 2.7.0 → 2.7.1 (patch)

## [27.0.2] - 2026-08-25

### Fixed
- Resolve static analysis findings in relation-republication tests.

## [27.0.1] - 2026-08-24

### Added
- Add durable jobs for republishing explicitly selected persisted relations through the existing relation listener.

## [27.0.0] - 2026-08-24

### Added
- Add durable process-data backfill jobs with YAML APIs, atomic outbox command dispatch, and concurrent task execution.

### Changed
- Complete record-only jobs from 26.3.0 as failed during migration.

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 39.5.0 -> 40.1.0 (major)

## [26.3.1] - 2026-08-20

### Added
- Dispatch relation-reevaluation tasks through the transactional outbox and execute them idempotently against all
  stored process data.

### Changed
- Harden the relation-reevaluation API contract and retain completed maintenance jobs for 30 days by default.

## [26.3.0] - 2026-08-20

### Added
- Add an opt-in YAML API and durable job/task storage for creating and retrieving relation-reevaluation jobs.

## [26.2.0] - 2026-08-19

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 39.0.1 → 39.5.0 (minor)
- **com.google.guava:guava**: 33.6.0-jre → 33.7.1-jre (minor)
- **systeminformation**: 5.31.17 → 5.33.1 (minor)
- **qs**: 6.15.2 → 6.15.3 (patch)
- **prettier**: 3.8.1 → 3.9.6 (minor)
- **ng-mocks**: 14.15.2 → 14.17.2 (minor)
- **jest-environment-jsdom**: 30.3.0 → 30.4.1 (minor)
- **jest**: 30.3.0 → 30.4.2 (minor)
- **eslint**: 10.8.0 → 10.8.1 (patch)
- **cypress**: 15.15.0 → 15.21.0 (minor)
- **ajv**: 8.18.0 → 8.20.0 (minor)
- **@oblique/oblique**: 15.1.2 → 15.4.4 (minor)
- **@jeap/jeap-frontend-license-checker**: 1.0.1 → 1.0.2 (patch)
- **@cypress/vite-dev-server**: 7.2.1 → 7.3.4 (minor)
- **@analogjs/vite-plugin-angular**: 2.3.1 → 2.7.0 (minor)

## [26.1.1] - 2026-08-18

### Changed
- Replaced the frontend license checker with `@jeap/jeap-frontend-license-checker`. The generated third-party notices now
  carry the full license texts of the redistributed dependencies, and the license steps run as part of the npm frontend
  build.

## [26.1.0] - 2026-08-18

### Changed
- Pin the npm `overrides` in `jeap-process-context-ui/package.json` to exact versions and require pinned overrides in
  `renovate.json`. Range overrides made Renovate apply new versions as lockfile-only updates via
  `npm install <pkg>@<version> --package-lock-only`, which npm rejects with `EOVERRIDE` because the override then
  conflicts with a direct dependency.

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 39.0.0 → 39.0.1 (patch)
- **picomatch**: 4.0.4 → 4.0.5 (patch)

## [26.0.0] - 2026-08-14

### Changed

- Update **ch.admin.bit.jeap:jeap-spring-boot-parent** from 38.3.0 to 39.0.0, resolving CVE-2026-54428 by upgrading
  **org.apache.httpcomponents.core5:httpcore5-h2** from 5.4.2 to 5.4.3.

## [25.1.0] - 2026-08-11

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 38.1.0 → 38.3.0 (minor)
- **systeminformation**: 5.31.17 → 5.33.1 (minor)
- **qs**: 6.15.2 → 6.15.3 (patch)
- **prettier**: 3.8.1 → 3.9.6 (minor)
- **picomatch**: 4.0.4 → 4.0.5 (patch)
- **ng-mocks**: 14.15.2 → 14.17.0 (minor)
- **jest-environment-jsdom**: 30.3.0 → 30.4.1 (minor)
- **jest**: 30.3.0 → 30.4.2 (minor)
- **eslint**: 10.8.0 → 10.8.1 (patch)
- **cypress**: 15.15.0 → 15.20.1 (minor)
- **ajv**: 8.18.0 → 8.20.0 (minor)
- **@typescript-eslint/parser**: 8.66.0 → 8.67.0 (minor)
- **@typescript-eslint/eslint-plugin**: 8.66.0 → 8.67.0 (minor)
- **@oblique/oblique**: 15.1.2 → 15.4.3 (minor)
- **@cypress/vite-dev-server**: 7.2.1 → 7.3.4 (minor)
- **@analogjs/vite-plugin-angular**: 2.3.1 → 2.6.4 (minor)

## [25.0.0] - 2026-08-06

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 38.0.1 → 38.1.0 (minor)
- **com.microsoft.playwright:playwright**: 1.61.0 → 1.62.0 (minor)
- **zone.js**: 0.15.1 → 0.16.2 (minor)
- **systeminformation**: 5.31.17 → 5.33.1 (minor)
- **qs**: 6.15.2 → 6.15.3 (patch)
- **prettier**: 3.8.1 → 3.9.6 (minor)
- **picomatch**: 4.0.4 → 4.0.5 (patch)
- **ng-mocks**: 14.15.2 → 14.16.1 (minor)
- **jest-environment-jsdom**: 30.3.0 → 30.4.1 (minor)
- **jest**: 30.3.0 → 30.4.2 (minor)
- **husky**: 8.0.3 → 9.1.7 (major)
- **fast-uri**: 3.1.5 → 4.1.2 (major)
- **eslint**: 9.39.4 → 10.8.0 (major)
- **cypress**: 15.15.0 → 15.20.0 (minor)
- **angular-oauth2-oidc**: 20.0.2 → 22.0.2 (major)
- **ajv**: 8.18.0 → 8.20.0 (minor)
- **@typescript-eslint/parser**: 8.46.2 → 8.66.0 (minor)
- **@typescript-eslint/eslint-plugin**: 8.46.2 → 8.66.0 (minor)
- **@oblique/oblique**: 15.1.2 → 15.4.3 (minor)
- **@cypress/vite-dev-server**: 7.2.1 → 7.3.4 (minor)
- **@analogjs/vite-plugin-angular**: 2.3.1 → 2.6.4 (minor)

## [24.1.2] - 2026-08-04

### Changed

- Update Angular to 21.2.19 and fast-uri to 3.1.5 to fix security vulnerabilities.

## [24.1.1] - 2026-08-02

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 38.0.0 → 38.0.1 (patch)

## [24.1.0] - 2026-07-30

### Added
- New property `jeap.processcontext.frontend.pams-enabled` (default `true`) to deactivate the PAMS/ePortal
  integration. With `pams-enabled: false`, the UI does not contact the ePortal backend, hides the header
  controls served by PAMS and mocks the PAMS session; `pams-environment` is then no longer needed.
- Documentation in `docs/`: getting started, architecture, process templates, configuration, user interface,
  operations and template migration.

### Changed
- The frontend build is no longer bound to a profile, it always runs.

### Fixed
- Add the missing `processRelationPatterns` definition to the process template JSON schema. Templates using
  process relations were flagged as invalid by the schema although they are supported.
- Correct the documentation of process templates: tasks carry no `label` and completions no `reason`, both
  texts come from the translations. Correct the default of the template migration `lock-at-most` property and
  document the previously undocumented properties and metrics.

## [24.0.0] - 2026-07-29

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 37.6.0 → 38.0.0 (major)

## [23.2.0] - 2026-07-26

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 37.4.0 → 37.6.0 (minor)

## [23.1.0] - 2026-07-23

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 37.2.0 → 37.4.0 (minor)

## [23.0.1] - 2026-07-22

### Fixed
- Update transitive frontend dependency fast-uri 3.1.2 → 3.1.4 to fix CVE-2026-13676 and CVE-2026-16221

## [23.0.0] - 2026-07-21

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 36.10.0 → 37.0.0 (major)

## [22.5.0] - 2026-07-18

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 36.9.0 → 36.10.0 (minor)

## [22.4.0] - 2026-07-16

### Added
- Implement ui browser integration tests.

## [22.3.0] - 2026-07-15

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 36.7.0 → 36.9.0 (minor)

## [22.2.0] - 2026-07-13

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 36.3.1 → 36.7.0 (minor)

## [22.1.0] - 2026-07-08

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 36.2.0 → 36.3.1 (minor)

## [22.0.0] - 2026-07-06

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 36.1.0 → 36.2.0 (minor)
- **org.testcontainers:testcontainers-bom**: 1.21.4 → 2.0.5 (major)

## [21.0.1] - 2026-07-01

### Fixed

- Add missing `test` scope to test/mock dependencies: `spring-boot-starter-test` in `jeap-process-context-plugin-api`, `jeap-process-context-domain-test` in `jeap-process-context-repository-jpa` and `jeap-process-context-adapter-rest-api`, and `spring-security-test` in `jeap-process-context-adapter-rest-api`

## [21.0.0] - 2026-06-30

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 35.11.0 → 36.1.0 (major)
- **org.codehaus.mojo:exec-maven-plugin**: 3.5.0 → 3.6.3 (minor)
- **org.codehaus.mojo:build-helper-maven-plugin**: 3.6.0 → 3.6.1 (patch)

## [20.5.0] - 2026-06-23

### Changed

- Update parent from 35.6.0 to 35.11.0

## [20.4.1] - 2026-06-16

### Changed

- Update frontend dependencies to fix security vulnerabilities (Angular to 21.2.17, form-data, qs)

## [20.4.0] - 2026-06-12

### Changed

- Update parent from 35.5.0 to 35.6.0

## [20.3.0] - 2026-06-11

### Added

- Add dependency `jeap-spring-boot-web-config-starter`

### Changed

- Update default Content Security Policy (CSP) for the SPA frontend to be compatible with Oblique and the ePortal/PAMS
  service-navigation widget

### Fixed

- Fix frontend unit test execution after the Angular 21 / jest-preset-angular upgrade and run the UI test suite during
  the Maven build before the production build
- Make the Cypress component tests run locally and on CI without a host-specific Xvfb setup, and ensure the Cypress
  binary is installed before running them
- Replace the deprecated multi-parameter `QdApplicationRoleFilter.hasRole` call with a complete role filter
- Migrate to SP4 webmvc starter

## [20.2.0] - 2026-06-09

### Changed

- Remove PcsReleaseProperties and the `jeap.processcontext.release.min-version` startup check, as it is no longer needed after the v17 migration period

## [20.1.1] - 2026-06-08

### Changed

- Update js-cookie to 3.0.8 due to CVE-2026-46625

## [20.1.0] - 2026-06-04

### Changed

- Update parent from 35.0.0 to 35.3.0
- update guava from 33.5.0-jre to 33.6.0-jre

## [20.0.0] - 2026-05-28

### Changed

- Official release with spring boot 4
- Pin tmp to 0.2.6 due to CVE-2026-44705

## [18.8.0] - 2026-04-29

### Changed

- Update quadrel-enterprise-ui/auth to fix Lodash vulnerability

## [18.7.0] - 2026-04-16

### Changed

- Update parent from 33.2.0 to 33.3.0

## [18.6.0] - 2026-04-13

### Changed

- Update parent from 33.1.1 to 33.2.0

## [18.5.0] - 2026-04-09

### Changed

- Update parent from 33.1.0 to 33.1.1

## [18.4.0] - 2026-04-09

### Changed

- Update parent from 33.0.0 to 33.1.0

## [18.3.0] - 2026-04-02

### Changed

- Update parent from 32.0.0 to 33.0.0

## [18.2.1] - 2026-04-01

### Changed

- Updated @quadrel-enterprise-ui/auth to version 20.1.2

## [18.2.0] - 2026-03-31

### Changed

- Update parent from 31.5.0 to 32.0.0

## [18.1.1] - 2026-03-27

### Fixed

- Refactor app.module.ts to inject QdConfigService directly and remove deferred injector usage

## [18.1.0] - 2026-03-26

### Changed

- Update parent from 31.4.0 to 31.5.0

## [18.0.0] - 2026-03-23

### Changed

- Update to Angular 21, Angular Material 21, Angular ESLint 21 and Oblique 15
- Update @quadrel-enterprise-ui/auth to v20.1.0
- Update @types/jest to v30.0.0
- Update @typescript-eslint/* to v8.46.2
- Update cypress to v15.12.0
- Update eslint to v9.39.4
- Update husky to v8.0.3
- Update jest to v30.3.0
- Update ng-mocks to v14.15.2
- Update prettier to v3.8.1
- Update typescript to 5.9.3
- Update zone.js to ^0.15.1
- Update @popperjs/core to v2.11.8
- Migrate Cypress component test dev server from webpack (`@angular-devkit/build-angular`) to Vite (`@analogjs/vite-plugin-angular`)

## [17.2.0] - 2026-03-23

### Changed

- Update parent from 31.2.0 to 31.4.0

## [17.1.1] - 2026-03-18

### Changed

- Add property `jeap.processcontext.kafka.topic-check` to disable topic check at startup in profiles other than local
- Update parent from 31.0.0 to 31.2.0

## [17.1.0] - 2026-03-12

### Changed

- Update parent from 30.20.0 to 31.0.0

## [17.0.0] - 2026-03-05

### Changed

- **Major version with improved performance for high-volume processes.**
- Make sure to follow the upgrade guide for v17 when upgrading to this version!
- Removed unused features (process lifecycle events, milestones, REST-based process creation, snapshot conditions).
- Removed the use of the following topics:
  - _app_-process-createprocessinstance
  - _app_-process-instance-completed
  - _app_-process-instance-created
  - _app_-process-state-changed
- Removed the _process_event_ and _process_update_ tables.
- Updated the _PCS Condition API_ to use query-based message access instead of in-memory collections.
- Cleaned up deprecated API types and renamed packages from `event` to `message`.
- Added paging to all collections in the UI.

## [16.4.0] - 2026-03-02

### Changed

- Update parent from 30.15.0 to 30.18.0

## [16.3.0] - 2026-02-11

### Changed

- Add configuration property "jeap.processcontext.kafka.message-consumer-paused" (default false) to be able to pause
  processing of messages in preparation of next major version
- Remove property jeap.processcontext.process-updates.auto-start

## [16.2.1] - 2026-01-28

### Changed

- Fixed SVG icon set by using icons from assets/obliqueIcons.svg.

## [16.2.0] - 2026-01-28

### Changed

- Add configuration property "jeap.processcontext.process-updates.auto-start" (default true) to be able to disable
  processing of process updates in preparation of next major version
- Update parent from 30.12.0 to 30.15.0

## [16.1.0] - 2026-01-26

### Changed

- Update parent from 30.12.0 to 30.14.0

## [16.0.0] - 2026-01-23

### Removed

- The milestone feature has been removed. Milestones are no longer supported in process templates and
  the milestone data of existing process instances is deleted during the database migration. Milestones have not been
  used in any PCS instances.

## [15.0.0] - 2026-01-21

### Removed

- Process instance creation using the REST API has been removed, process instances are created using domain events
  or CreateProcessInstanceCommands only.

## [14.13.0] - 2026-01-15

### Changed

- Update parent from 30.7.0 to 30.8.0
- update testcontainers from 1.21.3 to 1.21.4

## [14.12.0] - 2026-01-07

### Changed

- Update parent from 30.6.0 to 30.7.0

## [14.11.0] - 2025-12-23

### Changed

- Update parent from 30.5.0 to 30.6.0

## [14.10.0] - 2025-12-19

### Changed

- Update parent from 30.4.0 to 30.5.0

## [14.9.0] - 2025-12-17

### Changed

- Update parent from 30.3.0 to 30.4.0
- Add jakarta.validation-api to jeap-process-context-plugin-api for @NotNull instead of using codehaus @NotNull  

## [14.8.0] - 2025-12-16

### Changed

- Update parent from 30.2.0 to 30.3.0

## [14.7.0] - 2025-12-08

### Changed

- Update parent from 30.1.0 to 30.2.0

## [14.6.0] - 2025-12-05

### Changed

- Update parent from 30.0.1 to 30.1.0

## [14.5.0] - 2025-12-03

### Changed

- Performance optimization: Avoid correlation queries if process templates do not use correlation by process data

## [14.4.0] - 2025-12-03

### Changed

- Update parent from 29.4.0 to 30.0.0

## [14.3.0] - 2025-12-02

### Changed

- Update parent from 29.2.0 to 29.4.0

## [14.2.0] - 2025-11-28

### Changed

- Update parent from 28.3.0 to 29.2.0

## [14.1.1] - 2025-11-28

### Changed

- Update maven-plugin-plugin to 3.15.2 for Java 25 compatibility

## [14.1.0] - 2025-11-14

### Changed

- Update parent from 27.4.0 to 28.3.0

## [14.0.0] - 2025-11-06

### Changed

-  Breaking Change
    - **Removed** the PostgreSQL `afterMigrate` script (previously required only for Cloud Foundry).
    - **Cloud Foundry deployments are no longer supported** starting with this version.

## [13.25.0] - 2025-10-24

### Changed

- Update to Oblique 14 and Angular 20

## [13.24.0] - 2025-10-03

### Changed

- Update parent from 27.3.0 to 27.4.0

## [13.23.0] - 2025-09-29

### Changed

- Update parent from 27.2.0 to 27.3.0

## [13.22.1] - 2025-09-25

### Changed

- Fix license plugin configuration

## [13.22.0] - 2025-09-19

### Changed

- Update parent from 27.1.1 to 27.2.0

## [13.21.0] - 2025-09-11

### Changed

- Update parent from 26.76.0 to 27.1.1

## [13.20.0] - 2025-09-02

### Changed

- Update parent from 26.75.1 to 26.76.0

## [13.19.1] - 2025-09-01

### Changed

- Replace process archive maven plugin with archive type maven dependencies for generated java bindings

## [13.19.0] - 2025-08-29

### Changed

- Update parent from 26.74.0 to 26.75.1

## [13.18.0] - 2025-08-26

### Changed

- Update parent from 26.73.0 to 26.74.0

## [13.17.0] - 2025-08-15

### Changed

- Update parent from 26.72.0 to 26.73.0

## [13.16.0] - 2025-08-05

### Changed

- Update parent from 26.71.0 to 26.72.0

## [13.15.0] - 2025-07-25

### Changed

- Update parent from 26.68.0 to 26.71.0

## [13.14.0] - 2025-07-08

### Changed

- Update parent from 26.67.0 to 26.68.0
- update guava from 33.4.8-jre to 33.5.0-jre

## [13.13.0] - 2025-07-04

### Changed

- Update parent from 26.65.0 to 26.67.0

## [13.12.0] - 2025-06-30

### Changed

- relation listener supports feature flags for relation patterns
- Update parent from 26.62.0 to 26.65.0

## [13.11.0] - 2025-06-19

### Changed

- correct bug system-name instead of service name
- Update parent from 26.61.0 to 26.62.0

## [13.10.0] - 2025-06-17

### Changed

- Update parent from 26.57.0 to 26.61.0
- update guava from 33.4.0-jre to 33.4.8-jre
- update testcontainers from 1.20.4 to 1.21.3

## [13.9.0] - 2025-06-13

### Changed

- Update parent from 26.55.0 to 26.57.0

## [13.8.0] - 2025-06-06

### Changed

- Update parent from 26.53.0 to 26.55.0

## [13.7.0] - 2025-05-28

### Changed

- Update parent from 26.43.2 to 26.53.0
- Do not instantiate a new timedAspect bean (already instantiated in jeap-spring-boot-parent)

## [13.6.0] - 2025-05-13

### Added

- The new MessageFilter interface enables filtering of specific message types without consuming the messages that are filtered out.

## [13.5.0] - 2025-04-15

### Changed

- Update parent from 26.42.0 to 26.43.2

## [13.4.0] - 2025-04-01

### Changed

- Update parent from 26.41.3 to 26.42.0

## [13.3.0] - 2025-04-01

### Changed

- Messages and tasks in process detail UI are now sorted by message creation time instead of reception time

## [13.2.2] - 2025-04-01

### Changed

- Update parent from 26.35.0 to 26.41.3 (update was missing in last version)

## [13.2.1] - 2025-03-28

### Changed

- Update parent from 26.35.0 to 26.41.3

## [13.2.0] - 2025-03-07

### Changed

- Configure proxy to work around the issue https://github.com/aws/aws-sdk-java-v2/issues/4728 which is coming with the aws sdk update
- Update parent from 26.33.0 to 26.35.0
 
## [13.1.0] - 2025-03-06

### Changed

- Update parent from 26.26.0 to 26.33.0

## [13.0.0] - 2025-02-26

### Changed
- **BREAKING** - Removed default values for the following Spring properties:
  - `jeap.processcontext.frontend.logoutRedirectUri`

## [12.2.0] - 2025-02-26

### Added

- Added @bbc/apache2-license-checker for automated license checking at build time.
- Use @license-checker instead of @generate-license-file as license file generator package.

## [12.1.1] - 2025-02-19

### Changed

- Upgraded to jeap-spring-boot-parent version 26.26.0.

## [12.1.0] - 2025-02-18

### Changed

- Performance optimization of the housekeeping by dropping fk constraints to the `events` table
- Dropped foreign key constraint `events_event_data_events_id_fkey` from the table `events_event_data`.
- Dropped foreign key constraint `events_origin_task_ids_events_id_fkey` from the table `events_origin_task_ids`.
- Dropped foreign key constraint `events_user_data_events_id_fkey` from the table `events_user_data`.
- Dropped foreign key constraint `task_instance_planned_by_fkey` from the table `task_instance`.
- Dropped foreign key constraint `task_instance_completed_by_fkey` from the table `task_instance`.
- Changed the default batch size for the housekeeping queries [pages] from `100` to `500`

**Note:** In cases where the database contains large volumes of event data, Flyway may not be able to acquire the necessary lock time during operational hours to perform the database migration.
This can result in the service being unable to start properly.
**Recommendation:** Perform the database migration during a planned service downtime on a single instance, if you have a large amount of event data.

## [12.0.0] - 2025-02-12

### Changed
- Breaking: Removed the default value for the config property 'log.deep-link.base-url'. Add the property to your application
  configuration to enable links into your specific log aggregation system.
- Updated jeap parent and third party libraries to latest versions.
- Fixed SonarQube bug findings and security hotspots.
- Prepared the project for publication as open source on GitHub.
- Disable license plugins for service instances

## [11.1.1] - 2025-01-14

### Added

- Added the cycle mode to events_event_data_id_seq and events_origin_task_ids_id_seq, so that they will restart from the beginning after reaching its maximum value.

## [11.1.0] - 2025-01-14

### Changed

- Added the module jeap-process-context-service-instance which will instantiate a jeap process context service instance when used as parent project.

## [11.0.0] - 2025-01-09

### Changed

- Messages can no longer be consumed without a valid contract.
- At startup, the PCS validates contracts against the template to ensure that all necessary contracts are present. Otherwise, the startup will fail. 

## [10.8.1] - 2025-01-07

### Changed

- Update parent from 26.22.1 to 26.22.2

## [10.8.0] - 2025-01-06

### Changed

- Update parent from 26.21.1 to 26.22.1

## [10.7.0] - 2025-01-06

### Changed

- default value (3 days) for snapshot-retention-days removed
- the configuration (`jeap.processcontext.objectstorage.snapshot-retention-days`) is required if a snapshot bucket is defined

## [10.6.0] - 2024-12-19

### Changed

- Update parent from 26.16.0 to 26.21.1

## [10.5.0] - 2024-11-21

### Changed

- Migrated Header widget to Oblique Service Navigation

## [10.4.0] - 2024-11-19

### Changed

- The PCS no longer creates tasks in the state NOT_PLANNED at process start.
- Update to jeap-spring-boot-parent version 26.16.0

## [10.3.2] - 2024-11-18

### Changed

- Fixed builder and changed to angular-devkit/build-angular:browser.

## [10.3.1] - 2024-11-15

### Changed

- Fix 'Cypress could not verify that this server is running' error with baseUrl in component test after updating to v13. 
- See also: https://github.com/cypress-io/cypress/issues/27990

## [10.3.0] - 2024-11-08

### Changed

- Update to @angular/core@18 @angular/cli@18
- Update @oblique/oblique to v12.0.1
- Migrated standalone components to non-stnadalone to support Oblique v12
- Updated Cypress to v.13.15.2

### Fixed

- CVE-2024-39338 @Axios 1.6.8
- CVE-2024-4068 @Braces 3.0.2

## [10.2.0] - 2024-10-31

### Changed

- Update parent from 26.4.0 to 26.5.0

## [10.1.0] - 2024-10-17

### Changed

- Update parent from 26.3.0 to 26.4.0

## [10.0.1] - 2024-10-16

### Fixed
- UI: On process reload the task template view gets resettet. 

## [10.0.0] - 2024-10-10

### Changed
- BREAKING: removed support of hardcoded translations in process definitions
    - Template label, task label and process completion reason removed from process template definition
    - Process completion: reason removed from database (use message translation instead)
    - Process completion: name is now required in order to retrieve the according translation

### Added
- Startup check of required translations
- Default translations for standard user data and process completions

## [9.4.0] - 2024-10-09

### Changed
- Extended process context snapshots to contain user data and task data in ProcessSnapshot archive type version 2
  which is fully compatible to version 1. 

## [9.3.0] - 2024-10-01

### Added
- New UI: Task Details

## [9.2.0] - 2024-09-30

### Added
- Added support for task data in the backend

## [9.1.0] - 2024-09-20

### Changed

- Update parent from 26.0.0 to 26.3.0

## [9.0.1] - 2024-09-17

### Fixed
- Changed snapshot archive data type version of snapshots written to S3 from "1.0.0" to the correct "1". 
- Set the snapshotVersion as reference in ProcessSnapshotCreatedEvent

## [9.0.0] - 2024-09-16

### Changed

- Breaking: Removed support of custom task completion conditions: tasks can only be completed by domain events
- Store the UserData of all received messages in the db
- When a task instance is started or completed, the linked message is stored in the instance

## [8.2.1] - 2024-09-12

### Changed

- Set the processId as reference in ProcessSnapshotCreatedEvent 

## [8.2.0] - 2024-09-06

### Changed

- Update parent from 25.4.0 to 26.0.0

## [8.1.0] - 2024-09-04

### Changed

-  Added id fields populated by sequences as primary keys to the message data and the origin task id tables, also
   made the id on the process relation table a primary key. This is needed by the AWS database migration service
   to be able to migrate a PCS database to AWS.

## [8.0.0] - 2024-08-23

### Changed

- Breaking: Removed support of TaskPlanned and TaskCompleted events

## [7.24.0] - 2024-08-22

### Changed

- Update parent from 25.3.0 to 25.4.0

## [7.23.0] - 2024-08-13

### Changed

- Add new error page in case of forbidden access
- Update jeap-spring-boot-parent from 24.5.0 to 25.3.0

## [7.22.1] - 2024-07-18

### Changed

- Update com.google.guava to v.33.2.1-jre 

## [7.22.0] - 2024-07-16

### Changed

- Update parent from 24.4.0 to 24.5.0, including the upgrade to Spring Boot 3.3.1
- Metrics do not contain the word 'created' anymore, as it is now a Prometheus reserved word

## [7.21.1] - 2024-07-15

### Changes

- Fixed bug preventing the application to start when the snapshot feature was not active

## [7.21.0] - 2024-07-12

### Changes

- Update parent from 23.22.1 to 24.4.0
- Dropped some indices after an usage analysis (JEAP-4468)
 
## [7.20.0] - 2024-07-10

### Changes

- Added the capability to view process snapshots in the UI if a process instance has been deleted

## [7.19.0] - 2024-07-09

### Changes

- Added the option to configure the creation of process snapshots
- Added a process archive REST interface implementation for process snapshots
- Added the publishing of notification events for created snapshots
- Added housekeeping for snapshots
- Upgraded to jeap parent version 23.22.1

## [7.18.0] - 2024-05-06

### Changes

- Update frontend to Oblique version 11.1.0 and Angular version 17.3.6, including the toolchain
- Update to typescript 5

## [7.17.0] - 2024-04-26

### Changes

- Update parent from 23.12.1 to 23.16.0
- Move avro messages definitions to jeap-message-type-registry and get generated classes as dependency

## [7.16.1] - 2024-03-28

### Changes

- Added button to open logs related to given trace id for messages in UI
- Update parent from 23.12.0 to 23.12.1

## [7.16.0] - 2024-03-28

### Changes

- Update parent from 23.11.1 to 23.12.0

### Bugfix

- Task View will be activated when clicking on Process ID Link in Process Relations

## [7.15.0] - 2024-03-26

### Changed

- Trace Id of messages is now persisted and shown in PCS UI

## [7.14.1] - 2024-03-25

### Changed

- Removed unique constraint on process_instance_id in table process_instance_process_relations so that the same process
  can have multiple relations

## [7.14.0] - 2024-03-14

### Changed

- Update parent from 23.10.0 to 23.10.4

## [7.13.0] - 2024-03-05

### Changed

- Upgraded to jeap parent 23.10.0 (Spring Boot 3.2.3)

## [7.12.1] - 2024-02-05

### Changed

- Improve direct frontend route navigation redirection

## [7.12.0] - 2024-02-05

### Changed

- Update parent from 22.5.0 to 23.0.0

## [7.11.1] - 2024-01-31

### Fixed

- Fix mapping of Role in MessageData and MessageDTO

## [7.11.0] - 2024-01-29

### Changed

- Add new feature "joinType" to RelationPatterns

## [7.10.0] - 2024-01-25

### Changed

- Update parent from 22.2.3 to 22.5.0

## [7.9.0] - 2024-01-23

### Changed

- Update parent from 22.1.0 to 22.2.3

## [7.8.0] - 2024-01-16

### Changed

- Update parent from 22.0.0 to 22.1.0

## [7.7.2] - 2024-01-16

### Bugfix

- Navigating in UI works again

## [7.7.1] - 2024-01-12

### Changed

- Messages in UI show now most recent first

## [7.7.0] - 2024-01-11

### Changed

- Trigger the creation/completion of tasks after the creation of a process instance from a domain event

## [7.6.0] - 2024-01-09

### Changed

- Update parent from 21.3.1 to 22.0.0

## [7.5.0] - 2024-01-03

- upgrade to jeap-parent 21.3.1
- remove bootstrap configuration

## [7.4.0] - 2023-12-21

- upgrade to jeap-parent 21.2.2
- add multi cluster support for messages defined in process template

## [7.3.0] - 2023-12-14

- upgrade to jeap-parent 21.2.0 (spring boot 3.2)

## [7.2.1] - 2023-12-12

### Fixed

Set correct frontend origin based on application URL configuration

## [7.2.0] - 2023-12-07

- added support for conditional task instantiation for observed and dynamic tasks

## [7.1.0] - 2023-11-27

- added process relations

## [7.0.1] - 2023-11-28

- fix housekeeping lock-up issues

## [7.0.0] - 2023-11-21

- ugprade to jeap-parent 21.0.0 with multicluster support in jeap-messaging

## [6.3.0] - 2023-10-23

- added the activity view of tasks
- added italian translations

## [6.2.0] - 2023-10-02

- support for internationalization of process templates
- internationalization of all texts in UI
- update jeap-spring-boot-parent from 20.5.0 to 20.6.1

## [6.1.0] - 2023-09-18

- add support for observing process-related commands
- rename event to message in API, templates and internal models (backwards compatible)

## [6.0.3] - 2023-08-25

- update flyway scripts for h2 to work lowercase

## [6.0.2] - 2023-08-25

- Set spring.jpa.properties.hibernate.timezone.default_storage=NORMALIZE

## [6.0.1] - 2023-08-25

- Update parent from 20.0.0 to 20.0.2
- Remove hardcoded public prefix in flyway script for h2 (only for unittests)

## [6.0.0] - 2023-08-16

- Migration Spring Boot 3

## [5.33.0] - 2023-08-09

### Changed

- Update parent from 19.16.1 to 19.17.0

## [5.32.0] - 2023-08-09
- Changed the RelationListener plugin interface to accept a collection of relations instead of just one relation. This is a
  breaking change in the plugin API and you will have to upgrade the Transparenza process context relation listener dependency
  in your PCS to a matching version, i.e. >= 2.5.0.

## [5.31.0] - 2023-08-08

### Changed

- Update parent from 19.15.1 to 19.16.1

## [5.30.1] - 2023-07-18

- Update to parent 19.15.1
- Re-using embedded kafka / spring context to speed up integration tests

## [5.30.0] - 2023-07-12

- Fixed missing contract exception thrown for ProcessContextOutdatedEvent and ProcessContextStateChangedEvent.
- Fixed late correlation would correlate events from an unrelated process under specific circumstances.
- Added a configuration option and a plugin interface to allow the process instantiation by an event to depend on a condition.

## [5.29.1] - 2023-07-07

### Fixed

- works now with PAMS

### Changed

- Changed the Icons in UI from because Oblique does not support Fontawesome anymore


## [5.29.0] - 2023-06-28

### Changed

- updated UI to Oblique 10 and Angular 15
- added Cypress Component Tests

## [5.28.0] - 2023-06-22

### Changed

- updated to jeap-spring-boot-parent 19.13.0 (refactoring of avro serialization and deserialization in jeap-messaging)
- removed deprecated support for internal messages as strings

## [5.27.0] - 2023-06-13

### Changed

- Improved accuracy of metrics, added new metrics for state change events

## [5.26.0] - 2023-05-30

### Changed

- Update parent from 19.10.1 to 19.12.1

## [5.25.0] - 2023-05-24

### Changed

- Replace UUID v4 with UUID v7 (time-based UUID bit layout based on the Unix Epoch timestamp)

## [5.24.1] - 2023-05-08

### Fixed

- Fixed an exception being thrown when calling getReferences() on messages with no references, which since 
jeap-messaging 4.8.0 are optional 

## [5.24.0] - 2023-05-05

### Changed

- Introduce new time serie in ProcessEventService
- Replace @JeapTimed with @Timed

## [5.23.0] - 2023-04-06

### Changed

- ProcessDetail UI:
  - ID not in the title anymore
  - Task: Added plannedAt and completedAt. Removed some technical details.
  - Process Data, Events, Milestone and Relations are not collapsed by default anymore

## [5.22.0] - 2023-04-21

### Changed

- Update parent from 19.10.0 to 19.10.1

## [5.21.0] - 2023-04-18

### Added

- Introduce further time series for system performance evaluation

## [5.20.0] - 2023-03-31

### Changed

- Update parent from 19.2.0 to 19.8.0

### Added

- Fields plannedAt and completedAt to entity TaskInstance

## [5.19.1] - 2023-03-29

### Changed

- Added missing unique contraint on 'events' table to prevent storing the same event (event_name, idempotence_id) twice
  when two copies of it are received at the same time by the PCS. Before upgrading to this PCS version the database
  must have been cleaned from data that violates this constraint (if such data happens to exist).
- Added additional indices to speed up the housekeeping.

### Fixed

- Fixed database schema problem.
- Don't fail when setting the transient ProcessTemplate on a process instance multiple times.

## [5.19.0] - 2023-03-21

**!!! Do not install this version, there is a problem in the database schema which is fixed by version 5.19.1 !!!**

### Added

- Added support for configuring custom process completions. This PCS version needs to add optional fields to the
  process_instance table. In order to minimize the time needed for the database migration make sure to set the
  configurable PCS housekeeping to clean-up as much old/completed processes as possible before the upgrade.

## [5.18.0] - 2023-03-14

### Added

- Support dynamic single-instance tasks
- Reflect optional tasks in template migration
- Observation tasks with DomainEvents
- Changed the internal handling of event data that is associated with a process instance (in order to improve performance).

## [5.17.0] - skipped

## [5.16.0] - skipped

## [5.15.0] - 2023-03-02

### Added

- Plan tasks with DomainEvents

## [5.14.0] - 2023-02-21

### Changed

- Update parent from 19.0.1 to 19.2.0

## [5.13.0] - 2023-02-14

### Changed

- Changed the task 'cardinality' configuration by adding support for the configuration values 'SINGLE_INSTANCE' and
  'MULTI_INSTANCE' while deprecating the previous values 'SINGLE' and 'DYNAMIC'. Added the task 'lifecycle' configuration
  option with supported configuration values of 'STATIC', 'DYNAMIC' and 'OBSERVED'. To upgrade an existing configuration,
  replace 'cardinality' = 'SINGLE' with 'lifecycle' = 'STATIC' and 'cardinality' = 'DYNAMIC' with 'lifecycle' = 'DYNAMIC'.
  Using the 'cardinality' option with the values 'SINGLE' or 'DYNAMIC' is deprecated, but at the moment still supported.

## [5.12.0] - 2023-02-10

- For performance reasons, remove Spring Data queries in favor of native queries for batch message deletion

## [5.11.0] - 2023-02-10

- Deprecate TaskPlanned / TaskCompleted events (will be replaced with task planning using domain events)

## [5.10.0] - 2023-02-08

### Changed

- Important: This release requires a non-zero-downtime deployment because of database schema changes. Otherwise, you risk
  losing process instance updates. A non-zero-downtime deployment should not be a problem as the process context
  service works asynchronously on events and a short downtime does not impact its functionality (except for the
  process instance inspection UI, of course). To keep the number of process instances affected by the database
  migration on deployment small, your PCS instance should already have been configured to remove completed
  process instances rather sooner than later (see PCS housekeeping configuration).
- Improved performance when adding process data or relations and when there is a lag on process context outdated events.
- Relaxed unique condition of task instances to process instance id, origin task id and task type.

## [5.9.0] - 2023-02-01

### Added

- Add view `process-instance-by-id` for deep linking.


## [5.8.2] - 2023-01-13

### Fixed

- Upgraded to jeap parent 18.9.1.
- Fixed incompatibility with jeap security 11.5.0.

## [5.8.1] - 2022-12-12

### Fixed

- Fix incorrect task type check when completing a task by name

## [5.8.0] - 2022-12-12

### Changed

- Update parent from 18.5.0 to 18.6.2
- RestApiSecurityConfig: use new version of JeapJwtDecoderFactory
- ProcessContextContractsValidator use the new validator of jeap-messaging

## [5.7.0] - 2022-11-28

### Changed

- Update parent from 18.2.0 to 18.5.0

## [5.6.0] - 2022-10-31

### Changed

- Update parent from 18.0.0 to 18.2.0

## [5.5.1] - 2022-10-10

### Changed
- Restoring same SecurityFilterChain bean ordering in FrontendWebSecurityConfig as before on the deprecated WebSecurityConfigurerAdapter (by default 100).

## [5.5.0] - 2022-10-06

### Changed
- Updated parent from 17.3.0 to 18.0.0 (spring boot 2.7)

## [5.4.0] - 2022-09-21

### Changed

- Update parent from 17.2.2 to 17.3.0

## [5.3.1] - 2022-09-20

### Fixed

- Fixed the search query by process data to return only distinct processes

## [5.3.0] - 2022-09-13

### Changed

- Update parent from 17.0.0 to 17.2.2
- Remove component scan of jeap messaging and import kafka configurations separately in integration tests

## [5.2.0] - 12.08.2022

### Changed

- the property `triggersProcessInstantiation` is now a boolean
- updated to jeap-parent 17.0.0

## [5.1.2] - 30.05.2022

### Changed

- Set unique consumer group ID for domain event consumers per topic/eventname pair

## [5.1.1] - 30.05.2022

### Fixed

- Fixed duplicated process data exception in ProcessInstance when adding the same data with another role

## [5.1.0] - 19.05.2022

### Added

- Search with Process Data in UI

## [5.0.2] - 16.05.2022

### Changed

- Updated to jeap-parent 15.11.1 with jeap-messaging 3.7.1, no functional changes

## [5.0.1] - 13.05.2022

### Fixed

- MessageProcessingFailedEvent is no longer produced if a domain event with a (yet) unknown process ID is received. This
  is an expected situation when using async process instantiation and should not lead to an error.

## [5.0.0] - 09.05.2022

### Added

- Process instances can be created with the new command CreateProcessInstanceCommand. For this, a new topic must be
  created and defined with the variable `jeap.processcontext.kafka.topic.create-process-instance`.
- Process instances can be created with a domain event if the property `triggersProcessInstantiation` is set to true

### Changed

- External references from process instance deleted. Process data should be used instead. The rest interface still uses external references for the instantiation but this method of instantiation is deprecated. In the future, projects should preferably use either the instantiation with domain event or with the new command.
- Upgraded to jeap-spring-boot-parent 15.10.0


## [4.1.0] - 28.04.2022

### Changed

- Added systemId to Relation

## [4.0.2] - 14.04.2022

### Fixed

- Fixed security requirement declaration in OpenAPI config.

## [4.0.1] - 21.03.2022

### Fixed

- Fixed the paging problem in the housekeeping service

## [4.0.0] - 08.03.2022

### Changed

- The process context service no longer sets the 'javax.net.ssl.trustStore' property to the 'truststore.jks' resource on start-up.
  Therefore, you now will have to define the truststore for SSL connections yourself in your process context service instance. For
  microservices in Cloudfoundry you can do this e.g. in the Cloudfoundry manifest file.
- Upgraded to jeap-spring-boot-parent 15.5.1.

## [3.17.0] - 08.03.2022

### Added

* Create new task instances or mark old task instances as deleted in case of template migration
* Create new milestones instances or mark old milestones instances as deleted in case of template migration

## [3.16.0] - 04.02.2022

### Added

* Store template hash for migration detection

## [3.15.1] - 27.01.2022

### Fixed

* Removed initial non-null constraint on failed column when altering table

## [3.15.0] - 27.01.2022

### Changed

* Mark process updates as failed if unable to apply and continue with the next update

## [3.14.1] - 21.01.2022

### Added

* Displays the POM-Version from jEAP Process Context Service in UI

## [3.14.0] - 19.01.2022

### Changed

* Using avro domain events for internal communication for better integration with the jEAP error handling.
  This change is backwards-compatible.

## [3.13.0] - 14.01.2022

### Added

* Added housekeeping scheduling service to delete old data.

## [3.12.2] - 23.12.2021

### Changed

* update to jeap-spring-boot-parent 15.2.0 (spring boot 2.6.2)

## [3.12.1] - 14.12.2021

### Changed

* Correct error message when an unknown process origin ID is encountered in events (instead of NPE)

## [3.12.0] - 26.10.2021

### Added

* Added support for correlating a domain event by process data. Please see the jEAP blog post from October 26th 2021 for
  additional details.

## [3.11.0] - 15.09.2021

### Changed

* Refactored event storage: incoming events and their extracted data are now stored separately from process instances.
  This will allow late correlation of incoming events to process instances. When upgrading a process context service to
  this version make sure only one instance of the service is running in order to allow a clean migration of the
  persisted data to the refactored database schema. The flyway data migration might take quite a while on startup of the
  service if there are lots of events to migrate.
* Please note that the default flyway locations have changed, ```db/migration/postgres``` has been added:
  ```spring.flyway.locations=classpath:db/migration/common, classpath:db/migration/postgres, classpath:db/migration/postgrescluster```

## [3.10.0] - 21.07.2021

### Added

* UI: Added External References
* UI: Added Process Data
* UI: Added Event Data for each Event

## [3.9.0] - 09.07.2021

### Changed

* Upgraded to jeap-spring-boot-parent 14.2.0 (optimized kafka default configuration)

## [3.8.1] - 23.06.2021

### Changed

* Upgraded to jeap-spring-boot-parent 14.0.4 (spring boot 2.5.1)
* Renamed profile 'local' to 'local-pcs' to prevent it from being activated by the teams in their local PCS instances.

## [3.8.0] - 08.06.2021

### Added

* UI: Search with ProcessOriginId
* UI: Search with ExternalReference

### [3.7.1] - 04.06.2021

- Update jEAP parent to 14.0.3

### [3.7.0] - 01.06.2021

- Update jEAP parent to 14.0.0, including spring boot 2.5.0

### [3.6.3] - 12.05.2021

### Fixed

- Fix domain event acknowledge handling

## [3.6.2] - 10.05.2021

### Changed

- Remove unnecessary log statement

## [3.6.1] - 10.05.2021

### Changed

- Include contracts from message type registry when checking for publisher contracts

## [3.6.0] - 05.05.2021

### Changed

- Add 'relationshipPatterns' in ProcessTemplate

## [3.5.0] - 20.04.2021

### Changed

- Add ReferencesExtractor Interface to extract references from incoming events
- Add ProcessData in ProcessInstance and optional Role in EventData

## [3.4.1] - 08.03.2021

### Changed

- Updated jeap-spring-boot-parent to 13.6.7
- Updated QDAuth-Service to v1.0.19

## [3.4.0] - 24.02.2021

### Changed

- Added the option to correlate one domain event to more than one process instances.
- Added the option to correlate a domain event to a process instance by querying the external references of the existing
  process instances.

## [3.3.0] - 22.02.2021

### Changed

- Updated jeap-spring-boot-parent to 13.6.2 (REST tracing improvements, jeap-messaging contract logging improvements)

## [3.2.0] - 09.02.2021

### Changed

- Added the option to complete a task with a single instance by its task type name.

## [3.1.0] - 02.02.2021

### Changed

- Add PayloadExtractor Interface to extract data from incoming events

## [3.0.1] - 29.01.2021

### Changed

- Use QDAuth-Service v1.0.12 for jeap-process-context-ui

## [3.0.0] - 28.01.2021

### Changed

- Migrate from domainevent to jeap-messaging

## [2.0.2] - 15.01.2021

### Changed

- jeap-process-context-ui: Updated to Angular 10, Oblique 5 and integrated the QuadrelAuthService

## [2.0.1] - 17.12.2020

### Changed

- Changed Semantic Roles Resource from process-instance to processinstance

## [2.0.0] - 15.12.2020

### Changed

- Added Semantic Roles

## [1.3.6] - 2020-11-26

### Changed

- Updated jeap parent to 12.0.0 including javadoc and sources

## [1.3.5] - 2020-09-03

### Changed

- Updated jeap parent to 11.0.0

## [1.3.4] - 2020-09-03

### Changed

- Updated jeap parent to 9.0.0-76

## [1.3.3] - 2020-08-13

### Added

- Persist task planned event in process context

### Changed

- TasksCompletedMilestoneCondition accepts multiple task names

## [1.3.2] - 2020-08-11

### Added

- Improved UI design

## [1.3.1] - 2020-08-11

### Added

- Show milestones and events in UI

## [1.3.0] - 2020-07-31

### Added

- Listen to domain events, correlate domain events to process / tasks
- Add domain events to process context
- Add task completion condition based on domain events

## [1.2.0] - 2020-07-27

### Added

- Added milestones & milestone conditions
- Produce MilestoneReached events

## [1.1.0] - 2020-06-16

### Added

- Added Process-UI
- Comsume and Process TaskPlanned and TaskCompleted-Events
- Produce ProcessCreated and ProcessCompleted Events
- Configurable Role and Topic-Names
- Refactoring

## [1.0.1] - 2020-06-23

### Fixed

- Set default datasource URL to make application start on CF

## [1.0.0] - 2020-06-22

### Added

- Initial Skeleton

### Changed

Nothing

### Removed

Nothing
