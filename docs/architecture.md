---
status: done
---
# Architecture

The accounting service keeps the general ledger of the demo bank. It is a Spring Boot service that
exposes a REST API under `/accounting/v1` and publishes one Kafka event per booked journal entry.

## Components

- `JournalRestController` takes new journal entries and runs `JournalEntryRules` before booking.
- `JournalEntryCommandHandler` books the entry, updates `thoth_accounts` through `AccountBalanceJdbcRepository`
  and calls `JournalEntryPostedPublisher`.
- `TrialBalanceSnapshotJob` runs every night at 01:00 and stores totals in `thoth_trial_balance_snapshots`.
- `LedgerHealthIndicator` reports the service down when the ledger store cannot be read.

## Who calls it

The loans service (`msock-demo-loans`) calls the ledger, account and journal APIs through its `LedgerManager`
client, reads `thoth_accounts` for its balance check, and listens to `accounting.journal-entry-posted`.

## Deployment

The service runs on Kubernetes in the `core-banking` namespace (`k8s/`), and on two ledger hosts managed by
Ansible (`ansible/`). Local development uses `docker-compose.yml`.
