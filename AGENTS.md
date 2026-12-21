# AGENTS.md

Guidance for coding agents working on this repository. To *use* the service, read [README.md](README.md) and
[docs/](docs/) instead.

jEAP Process Context Service is a service template that observes distributed business processes without
orchestrating them. It correlates the events of other services to process instances defined by JSON process
templates and stores the process state in PostgreSQL; an Angular UI shows it. Downstream projects build an instance
on `jeap-process-context-service-instance` and extend it through the plugin API.
[docs/architecture.md](docs/architecture.md) and [docs/domain-model.md](docs/domain-model.md) explain the design.

## Build and test

```bash
./mvnw verify    # full build with all tests, including the UI
```

- The Maven build also builds and tests the UI (`jeap-process-context-ui`): `npm ci --force`, the Jest tests, the
  Cypress component tests (`startCypress.sh`) and the production build. It needs npm 22 or higher.
- The UI build checks the frontend licenses and rewrites `THIRD-PARTY-FRONTEND-LICENSES.md`
  (`jeap-frontend-license-checker`, configured in `jeap-license-check.json`).
- JPA tests and most ITs run on H2 in PostgreSQL mode. Kafka tests extend `KafkaAdapterIntegrationTestBase`
  (embedded Kafka, profile `local`). Only the S3 snapshot ITs start a container (RustFS, Testcontainers) and need
  Docker.
- UI-only commands (`npm start`, Cypress in the browser) are in the README.

## Modules

Hexagonal architecture. The domain holds the logic and the ports; the adapters implement them.

- `jeap-process-context-domain`: process instances, templates, messages, domain services and the ports
  (repositories, `Transactions`, `MetricsListener`).
- `jeap-process-context-plugin-api`: the interfaces instances implement ([docs/process-templates.md](docs/process-templates.md)).
- `jeap-process-context-adapter-*`: Kafka consumer, REST API, Micrometer metrics, S3 snapshot storage (optional).
- `jeap-process-context-repository-jpa`: JPA persistence and the Flyway migrations.
- `jeap-process-context-repository-template-json`: the JSON process templates.
- `jeap-process-context-message`: builders for the published events.
- `jeap-process-context-scs`: the Spring Boot application.
- `jeap-process-context-domain-test`: stubs for tests (`ProcessInstanceStubs`, `ProcessTemplateStubs`,
  `ProcessContextRepositoryFacadeStub`). When you change a stub, rebuild this module before the tests that use it.

## Persistence rules

- **Pre-generated ids.** Entities get a time-based UUID at construction (`Generators.timeBasedEpochGenerator()`).
  So JPA's `isNew()` is false, and `save()` calls `merge()`, not `persist()`. **Always use the return value of
  `save()`**: `@PrePersist` callbacks run on the managed copy, not on the original object.
- **No cascades.** Entities have no `@OneToMany(cascade = ...)` relations. JPQL joins across entities
  (`FROM ProcessInstance p, ProcessData d WHERE d.processInstance = p`) instead of navigating. Save a parent before
  its children.
- **Transient template fields.** `ProcessInstance` and `TaskInstance` hold the template and the task type as
  `@Transient` fields. They are restored after loading (`onAfterLoadFromPersistentState()`,
  `setTaskTypeFromTemplate()`).
- **Base classes.** `ImmutableDomainEntity` sets `createdAt`. `MutableDomainEntity` adds `modifiedAt` and
  `@Version` for optimistic locking.
- **Transactions.** The domain opens transactions through the `Transactions` port
  (`transactions.withinNewTransaction()`). REST reads use `@TransactionalReadReplica`.

## Database migrations

Flyway migrations live in `jeap-process-context-repository-jpa/src/main/resources/db/migration/`:

- `common/`: migrations for every database.
- `postgres/` and `h2/`: database-specific variants. The service runs `common` and `postgres`, the tests `common`
  and `h2`. A database-specific migration needs a variant with the same version in both folders.
- Name them `V1_0_N__description-with-hyphens.sql`.

## Documentation

Every change to a configuration property, a REST endpoint, the process template format, a metric or the UI
updates the matching page in [docs/](docs/). Link a new page from the Documentation section of the README.
