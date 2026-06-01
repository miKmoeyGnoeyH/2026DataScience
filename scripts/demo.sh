#!/bin/bash
set -euo pipefail

BASE="http://localhost:8080"
echo "=== Data Mesh Demo ==="

echo ""
echo "1. Ingest raw data"
curl -s -X POST "$BASE/api/raw/ingest" \
  -H "X-Requester-Role: researcher" \
  -H "X-Purpose: research" \
  -H "Content-Type: application/json" \
  -d '{"patient_id":"P001","name":"John Doe","rrn":"900101-1234567","gender":"M","birth_date":"1990-01-01","observation_type":"BP","observation_value":"120/80","diagnosis_code":"I10","diagnosis_description":"Essential hypertension"}'
echo ""

echo "2. List raw records"
curl -s "$BASE/api/raw" \
  -H "X-Requester-Role: researcher" \
  -H "X-Purpose: research" | python3 -m json.tool 2>/dev/null || curl -s "$BASE/api/raw" -H "X-Requester-Role: researcher" -H "X-Purpose: research"
echo ""

echo "3. Transform to CDM"
for id in $(seq 1 10); do
  curl -s -X POST "$BASE/api/cdm/transform/$id" \
    -H "X-Requester-Role: researcher" \
    -H "X-Purpose: research"
  echo ""
done

echo "4. De-identify with research policy"
curl -s -X POST "$BASE/api/deid/deidentify?policy=research" \
  -H "X-Requester-Role: researcher" \
  -H "X-Purpose: research"
echo ""

echo "5. FHIR Patient query"
curl -s "$BASE/api/fhir/Patient?policy=research" \
  -H "X-Requester-Role: researcher" \
  -H "X-Purpose: research" | python3 -m json.tool 2>/dev/null || curl -s "$BASE/api/fhir/Patient?policy=research" -H "X-Requester-Role: researcher" -H "X-Purpose: research"
echo ""

echo "6. Register catalog product"
curl -s -X POST "$BASE/api/catalog/register?productName=DeID-Patients&domainOwner=research-team&description=De-identified%20patient%20records" \
  -H "X-Requester-Role: admin" \
  -H "X-Purpose: governance" | python3 -m json.tool 2>/dev/null || curl -s "$BASE/api/catalog/register?productName=DeID-Patients&domainOwner=research-team&description=De-identified%20patient%20records" -H "X-Requester-Role: admin" -H "X-Purpose: governance"
echo ""

echo "7. Bulk export"
curl -s "$BASE/api/export/bulk?policy=research" \
  -H "X-Requester-Role: researcher" \
  -H "X-Purpose: research" | python3 -m json.tool 2>/dev/null || curl -s "$BASE/api/export/bulk?policy=research" -H "X-Requester-Role: researcher" -H "X-Purpose: research"
echo ""

echo "8. View audit logs"
curl -s "$BASE/api/audit" \
  -H "X-Requester-Role: auditor" \
  -H "X-Purpose: audit" | python3 -m json.tool 2>/dev/null || curl -s "$BASE/api/audit" -H "X-Requester-Role: auditor" -H "X-Purpose: audit"
echo ""

echo "=== Demo Complete ==="
