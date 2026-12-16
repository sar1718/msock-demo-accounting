-- SPDX-License-Identifier: Apache-2.0
-- Added for the MSOCK founder demo: nightly trial balance snapshots taken by TrialBalanceSnapshotJob.
CREATE TABLE thoth_trial_balance_snapshots (
  id                BIGSERIAL       NOT NULL,
  ledger_identifier VARCHAR(34)     NOT NULL,
  debit_total       NUMERIC(15, 5)  NOT NULL,
  credit_total      NUMERIC(15, 5)  NOT NULL,
  taken_on          TIMESTAMP(3)    NOT NULL,
  CONSTRAINT thoth_tb_snapshots_pk PRIMARY KEY (id)
);

CREATE INDEX thoth_tb_snapshots_taken_on_idx ON thoth_trial_balance_snapshots (taken_on);
