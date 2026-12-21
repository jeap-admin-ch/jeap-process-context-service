# Template Migration

The hash of a process template is persisted as soon as a process instance is created. If a template is
changed afterwards, the existing process instances are migrated.

## Context

The PCS records messages and assigns them to a process context, making the state of a process transparent.
Conditions can be formulated for when milestones are reached and when tasks are considered completed, which
in turn influences when the process itself is considered completed.

Processes are instantiated by the process origin, usually the service representing the starting point of the
process. The actual process logic lies in the services consuming and producing the messages assigned to the
process. Processes can be open for a long time until they are completed — usually days or weeks, i.e. across
deployments and releases of new features and process logic in those services.

Pure recording can happen relatively independently of the evolution of the process over time. Logic for
reaching milestones and completing tasks, and therefore the process, is more tightly coupled to the
occurrence of expected messages and thus to the flow of the process as defined in the template.

![Process templates describe observed message streams; business services own the process logic while instances may span template versions](images/template-migration-context.png)

## Constraints

| #  | Constraint                            | Description                                                                                                                                                                                                                                    |
|----|---------------------------------------|-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| R1 | Recording                             | The PCS records. It cannot intervene in or control the actual process flow, it only represents it. The process flow is determined solely by the current logic of the services participating in the process. Planning dynamic tasks is likewise the responsibility of those services. |
| R2 | "There is no process"                 | It follows that there is always exactly one productive version of a process — unless the participating services implement some kind of migration logic themselves. One could also argue that there is no process at all, only instances of connected message streams. |
| R3 | Changes in business logic and message flow are a fact | That process flows change over time while processes are still open is a fact determined by the participating services and their business logic. The genuinely difficult part of migration therefore lies in those services: they have to make sure the changed message flow still works with already instantiated flows. The PCS perceives the symptom — the observed process no longer matches the template that was active when the process was instantiated — and has to cope with the template changing. |
| R4 | Done means done                       | Completed processes stay completed; template migration does not reopen them. Completed tasks retain their final state. The scheduled migration selects non-completed instances; message-triggered updates can still apply template changes to an already completed instance.                                                                                                                              |

## Automated migration rules

These rules are applied automatically by the PCS after a template has been changed — time based in batch
mode, or as soon as a message is received for a process instance. See
[Template migration scheduler](configuration.md#template-migration-scheduler) for the configuration.

In general: for process instances in a non-final state, a re-evaluation of the state is always triggered when
the template has changed, so that new definitions (new process data etc.) are applied.

### Tasks

| Change in the process template | Task instance state | Migration rule                             |
|--------------------------------|---------------------|--------------------------------------------|
| New task type with `lifecycle=static` | – | Create a missing task instance initially in `UNKNOWN`; evaluate completion against existing messages. |
| New task type with `lifecycle=dynamic` or `observed` | – | No placeholder task is created by template migration; instances follow their message-driven lifecycle. |
| Task type deleted              | Non-final state     | Change the task instance state to `DELETED` |
| Task type deleted              | Final state         | No action                                  |

```mermaid
flowchart TD
    Added[New static task in changed template] --> Unknown[UNKNOWN]
    Unknown --> Evaluate[Evaluate against recorded messages]
    Evaluate -->|completion condition met| Completed[COMPLETED]
    Evaluate -->|not resolved| Decision[Project-specific business decision]
    Removed[Task type removed] --> Final{Task already final?}
    Final -->|yes| Keep[Keep final state]
    Final -->|no| Deleted[DELETED]
```

The diagram separates automatic evaluation from project-specific migration. It does not imply that
adding a template task starts new work in the business services.

### Messages

| Change in the process template | Migration rule                                                                          |
|--------------------------------|-------------------------------------------------------------------------------------------|
| New message reference          | No action — the message is consumed from now on                                          |
| Message reference deleted      | No action — the message is no longer consumed, already existing messages remain          |

### Message data

| Change in the process template  | Migration rule                                              |
|---------------------------------|-------------------------------------------------------------|
| New message data definition     | No action — the data is generated from now on               |
| Message data definition deleted | No action — existing message data remains                   |

### Process data

| Change in the process template  | Migration rule                                              |
|---------------------------------|-------------------------------------------------------------|
| New process data definition     | No action — the process data is generated from now on       |
| Process data definition deleted | No action — existing process data remains                   |

### Relations

| Change in the process template | Migration rule                                          |
|--------------------------------|---------------------------------------------------------|
| New relation pattern           | No action — the relation is created from now on         |
| Relation pattern deleted       | No action — existing relations remain                   |

### Process relations

| Change in the process template                    | Migration rule                                                                                  |
|---------------------------------------------------|-------------------------------------------------------------------------------------------------|
| New process relation pattern, or source added     | No action — the process relation is created from now on                                         |
| Source removed                                    | No action — existing process relations remain                                                   |
| Process relation pattern deleted                  | No action by the PCS — existing process relations remain. Keep the translations of the deleted pattern, see [Translations of removed process relation patterns](#translations-of-removed-process-relation-patterns) |
| Several patterns merged into one with `sources`   | No action by the PCS — existing process relations of the removed patterns remain, so processes that already have them keep showing both. Keep the name of one of the merged patterns and the translations of the others, see [Translations of removed process relation patterns](#translations-of-removed-process-relation-patterns) |

#### Translations of removed process relation patterns

Existing process relations keep the name of the pattern that created them. The PCS translates their roles with
the keys `<process-name>.<relation-name>.originRole` and `.targetRole` from the message bundles (see
[Internationalization](process-templates.md#internationalization)), also when the pattern no longer exists in the template.
The template validation at startup only checks the translations of the patterns still in the template, so a
missing key of a removed pattern is not detected then. It fails later: the process relations REST endpoint
and the snapshot creation of every process instance that has such a relation fail with
`No translation found in ResourceBundles for key ...`.

When deleting or merging process relation patterns:

- Keep the `originRole` and `targetRole` translations of every removed pattern in all message bundles as long as
  process instances with relations of that name exist, even though the keys look unused.
- When merging patterns, keep the name of one of them for the merged pattern — preferably the one most existing
  relations were created by — instead of introducing a new name. A relation is identified by its name and related
  process, so relations that already exist under the kept name are not created again by the merged pattern. A new
  name would duplicate every existing relation as soon as one of its source messages is received again, and would
  leave all old names to be kept in the bundles.

Example: `rel1` and `rel2` are merged into `rel1` with `sources`. The keys `<process-name>.rel2.originRole` and
`<process-name>.rel2.targetRole` must stay in the message bundles while process instances with a `rel2` relation
exist.

## Specific migration rules

For tasks that remain in `UNKNOWN` after automated migration and completion evaluation, the project
must determine the correct state from the business context. If a database migration script is needed,
it is application-specific. The PCS cannot infer business work that was never represented by the
recorded messages.
