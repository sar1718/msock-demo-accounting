# msock-demo-accounting (Repo A)

Accounting service of a demo bank, prepared for the **MSOCK founder demo**. It is based on
[Apache Fineract CN accounting](https://github.com/apache/fineract-cn-accounting) (Apache License 2.0,
upstream commit `0e9e7bb`) and was modified and extended for the demo.

## What this repo is for

| Demo step | What it uses here |
|---|---|
| K-1 SOCK A | This repository |
| SOCK of SOCKs | Loans (`msock-demo-loans`) calls 27 APIs here, reads `thoth_accounts`, listens to `accounting.journal-entry-posted` and reads `accounting.base-currency` |
| K-4 overlay | `msock-demo-accounting-k4-india` changes files at the same paths as this repo |

## What was added for the demo

- Posting rules (`JournalEntryRules`), a Kafka publisher, a table writer, a nightly job, a health check and metrics
- `server.contextPath` set to `/accounting/v1` (the upstream `/accounting/v1/*` made every route path wrong)
- OpenAPI and AsyncAPI files, Liquibase reference data, Backstage catalog, CODEOWNERS, CI workflow, docker-compose,
  Kubernetes, Ansible, Prometheus alerts and an SLO, a CycloneDX SBOM, a program manifest, docs and diagrams

All names, teams, hosts and values are made up for the demo.

## Licence

Apache License 2.0, see `LICENSE` and `NOTICE.txt`.
