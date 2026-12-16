---
status: done
---
# 0001 Publish journal entries to Kafka

## Context

The loans service needs to know when a disbursement or repayment is booked in the ledger.

## Decision

The accounting service publishes every booked entry to `accounting.journal-entry-posted`.

## Consequences

Loans no longer polls the ledger. Kafka becomes a dependency of both services.
