CREATE TABLE doctors (
    id UUID PRIMARY KEY,

    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,

    email VARCHAR(255) NOT NULL,
    phone VARCHAR(15),

    license_number VARCHAR(50) NOT NULL,
    specialization VARCHAR(50) NOT NULL,

    consultation_fee NUMERIC(12, 2) NOT NULL,

    active BOOLEAN NOT NULL DEFAULT TRUE,

    version BIGINT NOT NULL DEFAULT 0,

    created_at TIMESTAMPTZ NOT NULL,
    updated_at TIMESTAMPTZ NOT NULL
);

-- Case-insensitive uniqueness
CREATE UNIQUE INDEX uk_doctors_email
    ON doctors (LOWER(email));

CREATE UNIQUE INDEX uk_doctors_license
    ON doctors (UPPER(license_number));

-- Useful for active doctor listing and specialization filtering
CREATE INDEX idx_doctors_active_specialization
    ON doctors (active, specialization);