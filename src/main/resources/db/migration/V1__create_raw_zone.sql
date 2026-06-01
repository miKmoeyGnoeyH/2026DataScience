CREATE TABLE raw_record (
    raw_record_id   BIGSERIAL PRIMARY KEY,
    patient_id      VARCHAR(50)  NOT NULL,
    name            VARCHAR(200) NOT NULL,
    rrn             VARCHAR(20)  NOT NULL,
    gender          VARCHAR(10),
    birth_date      DATE,
    diagnosis_code  VARCHAR(20),
    diagnosis_description VARCHAR(500),
    observation_type       VARCHAR(100),
    observation_value      VARCHAR(200),
    observation_date       DATE,
    free_text_note         TEXT,
    source_system          VARCHAR(100) DEFAULT 'MANUAL',
    created_at     TIMESTAMP DEFAULT NOW(),
    updated_at     TIMESTAMP DEFAULT NOW()
);
