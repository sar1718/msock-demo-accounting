-- SPDX-License-Identifier: Apache-2.0
-- Added for the MSOCK founder demo: every account starts from a known opening balance.
UPDATE thoth_accounts SET balance = 0 WHERE balance IS NULL;
