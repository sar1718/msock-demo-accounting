---
status: done
---
# Data model

## Tables

- `thoth_ledgers`: the chart of ledgers and sub-ledgers.
- `thoth_accounts`: accounts and their running `balance`. Written by the accounting service, read by the loans service.
- `thoth_account_entries`: every movement on an account.
- `thoth_tx_types`: transaction type codes (seeded by Liquibase: `LDIS`, `LREP`, `LINT`).
- `thoth_trial_balance_snapshots`: nightly trial balance totals.
- `thoth_currencies` and `thoth_posting_limits`: reference data managed by Liquibase.

Journal entries themselves are stored in Cassandra (keyspace `seshat`).
