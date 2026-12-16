---
status: done
---
# Business rules

## Posting rules

Every journal entry is checked by `JournalEntryRules` before it is booked.

| Code | Rule |
|---|---|
| JE-01 | An entry has at least one debtor and one creditor |
| JE-02 | No amount may be zero or negative |
| JE-03 | Total debits equal total credits |
| JE-04 | An entry holds at most `accounting.journal.max-lines` lines |
| JE-05 | One entry moves at most `accounting.journal.posting-limit` |
| JE-06 | An entry may not be back-dated beyond the open period |

## Account states

An account must be `OPEN` to take postings. A `LOCKED` account takes no postings until it is unlocked.
A `CLOSED` account cannot be reopened once its balance is zero.
