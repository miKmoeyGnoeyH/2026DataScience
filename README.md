# Privacy-Preserving Data Mesh — Healthcare Data Sharing

Spring Boot 3.2 prototype of a privacy-preserving data mesh architecture for healthcare data sharing, featuring De-ID gates, FHIR-like APIs, dynamic masking, audit logging, and data lineage tracking.

## Quick Start

```bash
# Start PostgreSQL + App
docker-compose up --build

# Run demo pipeline
bash scripts/demo.sh
```

## Architecture

| Layer | Package | Description |
|-------|---------|-------------|
| Raw Zone | `raw` | Raw JSON ingestion |
| CDM | `cdm` | Canonical Data Model transformation |
| Validation | `validation` | Schema, required-field, and PHI-pattern validation gates |
| De-ID | `deid` | Pseudonymization, date shifting, age bucketing, text redaction |
| Policy Engine | `deid.policy` | Research (±30d), Commercial (±60d), Internal (±7d) |
| Catalog | `catalog` | Data product registry |
| FHIR API | `fhir` | Simplified Patient/Observation/Condition resources |
| Masking | `masking` | Role/purpose-based dynamic field masking |
| Audit | `audit` | Full access logging |
| Lineage | `lineage` | Transformation provenance tracking |

## API Endpoints

| Method | Path | Description |
|--------|------|-------------|
| POST | `/api/raw/ingest` | Ingest raw JSON record |
| GET | `/api/raw` | List all raw records |
| POST | `/api/cdm/transform/{id}` | Transform raw to CDM |
| POST | `/api/deid/deidentify?policy=` | De-identify with policy |
| GET | `/api/fhir/Patient?policy=` | FHIR Patient search |
| GET | `/api/fhir/Observation?policy=` | FHIR Observation search |
| GET | `/api/fhir/Condition?policy=` | FHIR Condition search |
| POST | `/api/validation/validate` | Validate payload |
| POST | `/api/catalog/register` | Register data product |
| GET | `/api/export/bulk?policy=` | Bulk export |
| GET | `/api/audit` | View audit logs |
| GET | `/api/lineage/{productId}` | View data lineage |

## Auth Headers

All `/api/**` endpoints require:
- `X-Requester-Role`: `researcher`, `clinician`, `auditor`, or `admin`
- `X-Purpose`: `research`, `treatment`, `audit`, or `governance`

## Running Tests

```bash
./gradlew test
```

Uses Testcontainers for PostgreSQL integration tests.

## Development

```bash
# Compile (skip tests)
./gradlew build -x test

# Run locally (requires PostgreSQL on localhost:5432)
SPRING_PROFILES_ACTIVE=docker ./gradlew bootRun
```
# 2026DataScience
