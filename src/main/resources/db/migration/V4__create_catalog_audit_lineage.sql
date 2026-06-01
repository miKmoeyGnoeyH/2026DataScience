CREATE TABLE catalog_product (
    product_id        VARCHAR(100) PRIMARY KEY,
    product_name      VARCHAR(200)  NOT NULL,
    domain_owner      VARCHAR(200)  NOT NULL,
    description       TEXT,
    schema_version    VARCHAR(20)   NOT NULL DEFAULT '1.0.0',
    sensitivity_level VARCHAR(20)   NOT NULL DEFAULT 'high',
    quality_score     DOUBLE PRECISION DEFAULT 0.0,
    lineage_id        VARCHAR(100),
    sla               TEXT,
    validation_status VARCHAR(20)   NOT NULL DEFAULT 'pending',
    status            VARCHAR(20)   NOT NULL DEFAULT 'active',
    registered_at     TIMESTAMP DEFAULT NOW()
);

CREATE TABLE audit_log (
    audit_id          BIGSERIAL PRIMARY KEY,
    requester_role    VARCHAR(20)   NOT NULL,
    purpose           VARCHAR(20)   NOT NULL,
    endpoint          VARCHAR(200)  NOT NULL,
    query_params      TEXT,
    timestamp         TIMESTAMP DEFAULT NOW(),
    returned_record_count INT DEFAULT 0,
    product_id        VARCHAR(100),
    success           BOOLEAN DEFAULT TRUE,
    error_message     TEXT
);

CREATE TABLE lineage_record (
    lineage_id         BIGSERIAL PRIMARY KEY,
    product_id         VARCHAR(100)  NOT NULL,
    raw_record_id      BIGINT,
    cdm_record_id      BIGINT,
    deid_record_id     BIGINT,
    transformation_step VARCHAR(100) NOT NULL,
    policy_profile     VARCHAR(20),
    transformation_description TEXT,
    timestamp          TIMESTAMP DEFAULT NOW()
);
