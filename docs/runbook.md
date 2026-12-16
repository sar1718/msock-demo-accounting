---
status: done
---
# Runbook

## Journal entries not published

Alert `JournalEntriesNotPublished`. Check that Kafka is reachable at `KAFKA_BOOTSTRAP_SERVERS`, then restart
one pod: `kubectl rollout restart deployment/accounting-service -n core-banking`.

## Trial balance does not balance

`TrialBalanceSnapshotJob` stops with "Trial balance does not balance". Compare the last two rows of
`thoth_trial_balance_snapshots` and find the journal entries booked in between.
