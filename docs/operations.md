# Operations

## Deployment

A business application packages the PCS with its templates, plugins and environment configuration.
Several replicas can run together, including during a rolling deployment; they share the database,
Kafka consumer group and snapshot store.

```mermaid
flowchart TB
    Browser[Browser: PCS frontend] -->|HTTPS| API[Application ingress and REST API]
    subgraph App[Business application deployment]
        A[PCS replica with templates and plugins]
        B[PCS replica with templates and plugins]
    end
    API --> A
    API --> B
    A --> Kafka[Kafka]
    B --> Kafka
    A --> DB[(Shared PostgreSQL)]
    B --> DB
    A --> S3[(Snapshot object store)]
    B --> S3
```

Kafka partition assignment serializes internal updates per process instance. See
[Template migration](template-migration.md) for instances that span template changes and
[Configuration](configuration.md) for the required infrastructure settings.

### Shutdown

On shutdown, the PCS stops its Kafka consumers before the Kafka producers: the consumers of the business messages
referenced by the templates stop in the same lifecycle phase as the other listener containers. Each of them finishes
the message it is processing, including the events it publishes, and then stops; the remaining messages of its last
poll are not acknowledged and are delivered again. The time a phase may take is limited by
`spring.lifecycle.timeout-per-shutdown-phase` (default 30 seconds). If an event cannot be sent anyway, the message is
reported to the Error Handling Service as a temporary failure and resubmitted (see
[Error handling](runtime-behavior.md#error-handling)).

## Scaling

The PCS has to be multi-instance capable: operating the application is the responsibility of the teams, and
it is not realistic to require that the service is never scaled and never deployed with zero downtime (which
requires at least temporary multi-instance operation).

The PCS scales with the number of instances and the number of partitions of the consumed topics:

- The partition count of the **business application topics** controls the parallelism while consuming
  incoming messages. Scaling is usually not necessary here, as those messages are consumed very quickly.
- The partition count of the **`process-outdated-internal` topic** controls the parallelism of the internal
  processing (state updates). Increasing it is recommended for instances under very high load.

The configured consumer capacity is `number of instances × listener concurrency`. For a single topic
and consumer group, active consumption is also limited by the topic's partition count. Consumers beyond
that count remain idle.

Set the listener concurrency in [Configuration](configuration.md#kafka).

## Housekeeping

Old data is deleted automatically from the database by a scheduled job, see
[Configuration](configuration.md#housekeeping).

## Maintenance jobs

PCS provides maintenance jobs for relation reevaluation, process-data backfill, and explicit relation republication.
The APIs are disabled by default and execute each target as a durable, independently tracked task. See
[Maintenance jobs](maintenance-jobs.md) for enablement, authorization, request and report formats, processing semantics, and
failure handling.

## Metrics

The PCS publishes metrics that allow it to be monitored and analysed in operation.

### Counters

| Metric name                                | Dimensions        | Value                             |
|--------------------------------------------|-------------------|-----------------------------------|
| `jeap_pcs_process_created_instances_total` | `process_template`| Number of created processes       |
| `jeap_pcs_processes_completed_total`       | `process_template`| Number of completed processes     |
| `jeap_pcs_messages_received_total`         | `first_processing`| Number of received messages       |
| `jeap_pcs_process_updates_processed_total` |                   | Number of processed process updates |
| `jeap_pcs_failed_process_updates_total`    |                   | Number of failed process updates  |
| `jeap_pcs_snapshot_created_total`          | `process_template`| Number of created process snapshots |

### Timers

Timers define several timelines per metric name, with the following suffixes. In addition, a histogram bucket
is created for 50%, 80% and 99% of all measurements (`quantile` tag).

| Suffix           | Meaning                       |
|------------------|-------------------------------|
| `_seconds`       | Measured duration             |
| `_seconds_count` | Number of measured durations  |
| `_seconds_sum`   | Total of the measured durations |
| `_seconds_max`   | Maximum measured duration     |

| Metric name                                        | Measures                                                                                       |
|----------------------------------------------------|--------------------------------------------------------------------------------------------------|
| `jeap_pcs_process_message`                         | Receiving a message                                                                             |
| `jeap_pcs_early_correlate_message`                 | Correlating a message to an origin process ID, either by correlation provider or by process data |
| `jeap_pcs_late_correlate_message`                  | Late correlation — correlating a message over newly created process data                        |
| `jeap_pcs_update_process_state`                    | Processing an outdated event, including the process update processing                           |
| `jeap_pcs_handle_message_for_process_instance`     | Processing a single message as part of the update of a process instance                         |
| `jeap_pcs_process_update`                          | Updating the state of a process instance, including task creation                               |
| `jeap_pcs_handle_pending_messages`                 | Finding and handling pending messages when a new process instance is created                     |
| `jeap_pcs_update_migrate`                          | Processing an event migrating a process instance because of a changed template                  |
| `jeap_pcs_migration_trigger`                       | Triggering the process instance migration for modified templates                                |
| `jeap_pcs_housekeeping_cleanup`                    | Duration of a housekeeping run                                                                  |
| `jeap_pcs_create_snapshot`                         | Creating a process snapshot                                                                     |
| `jeap_pcs_produce_process_snapshot_created_event`  | Producing a `ProcessSnapshotCreatedEvent`                                                       |
| `jeap_pcs_relation_service_new_process_data`       | Deriving new relations from newly created process data                                          |
| `jeap_pcs_relation_service_notify_listeners`       | Notifying the registered `RelationListener`s about new relations                                |
| `jeap_pcs_s3_client_*`                             | S3 client operations for snapshots (`put_object`, `get_object`, `head_bucket`, `list_objects`, and the bucket lifecycle configuration) |
| `jeap_pcs_repository_*`                            | Repository and query timers for database access, per entity (`processinstance`, `message`, `taskinstance`, `processdata`, `relation`, …) |

The exact S3 metric names are `jeap_pcs_s3_client_put_object`, `jeap_pcs_s3_client_get_object`,
`jeap_pcs_s3_client_head_bucket`, `jeap_pcs_s3_client_list_objects`,
`jeap_pcs_s3_client_get_bucketlifecycleconfiguration` and
`jeap_pcs_s3_client_put_bucketlifecycleconfiguration`. The old spelling
`jeap_pcss_s3_client_put_object` was a documentation typo.

Application-specific relation listeners may expose additional metrics. Older Transparenza integrations
used `jeap_pcs_transparenza_relations_commands_created` (`relationsCount`) and
`jeap_pcs_transparenza_relations_commands_sent` (`commandsCount`). These are not core PCS metrics;
check the listener installed in the instance when migrating dashboards.

In addition, the state of the [feature flags](process-templates.md#relation-patterns-with-a-feature-flag) is
published as the `feature_flag` gauge.

## Error handling

For business-message failures and their classification, see [Error handling](runtime-behavior.md#error-handling).
Maintenance tasks use separate [delivery and failure semantics](maintenance-jobs.md#delivery-and-failure-semantics).
