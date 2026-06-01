CREATE TABLE deid_patient (
    deid_patient_id    BIGSERIAL PRIMARY KEY,
    cdm_patient_id     BIGINT REFERENCES cdm_patient(cdm_patient_id),
    pseudonymized_id   VARCHAR(100) NOT NULL,
    gender             VARCHAR(10),
    age_group          VARCHAR(10),
    shifted_birth_date DATE,
    policy_profile     VARCHAR(20)  NOT NULL,
    created_at         TIMESTAMP DEFAULT NOW()
);

CREATE TABLE deid_observation (
    deid_observation_id     BIGSERIAL PRIMARY KEY,
    cdm_observation_id      BIGINT REFERENCES cdm_observation(cdm_observation_id),
    pseudonymized_patient_id VARCHAR(100),
    observation_type        VARCHAR(100),
    observation_value       VARCHAR(200),
    shifted_observation_date DATE,
    redacted_note           TEXT,
    policy_profile          VARCHAR(20) NOT NULL,
    created_at              TIMESTAMP DEFAULT NOW()
);

CREATE TABLE deid_condition (
    deid_condition_id   BIGSERIAL PRIMARY KEY,
    cdm_condition_id    BIGINT REFERENCES cdm_condition(cdm_condition_id),
    pseudonymized_patient_id VARCHAR(100),
    diagnosis_code      VARCHAR(20),
    diagnosis_description VARCHAR(500),
    shifted_date        DATE,
    policy_profile      VARCHAR(20) NOT NULL,
    created_at          TIMESTAMP DEFAULT NOW()
);
