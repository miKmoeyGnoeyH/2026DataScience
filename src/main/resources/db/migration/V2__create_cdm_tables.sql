CREATE TABLE cdm_patient (
    cdm_patient_id BIGSERIAL PRIMARY KEY,
    raw_record_id  BIGINT REFERENCES raw_record(raw_record_id),
    patient_id     VARCHAR(50) NOT NULL,
    name           VARCHAR(200),
    rrn            VARCHAR(20),
    gender         VARCHAR(10),
    birth_date     DATE,
    age            INT,
    created_at     TIMESTAMP DEFAULT NOW()
);

CREATE TABLE cdm_observation (
    cdm_observation_id BIGSERIAL PRIMARY KEY,
    raw_record_id      BIGINT REFERENCES raw_record(raw_record_id),
    patient_id         VARCHAR(50),
    observation_type   VARCHAR(100),
    observation_value  VARCHAR(200),
    observation_date   DATE,
    free_text_note     TEXT,
    created_at         TIMESTAMP DEFAULT NOW()
);

CREATE TABLE cdm_condition (
    cdm_condition_id   BIGSERIAL PRIMARY KEY,
    raw_record_id      BIGINT REFERENCES raw_record(raw_record_id),
    patient_id         VARCHAR(50),
    diagnosis_code     VARCHAR(20),
    diagnosis_description VARCHAR(500),
    observation_date   DATE,
    created_at         TIMESTAMP DEFAULT NOW()
);
