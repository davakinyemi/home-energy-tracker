CREATE TABLE users (
    id UUID PRIMARY KEY DEFAULT uuidv7(),
    name VARCHAR(100) NOT NULL,
    surname VARCHAR(100) NOT NULL,
    email VARCHAR(254) NOT NULL,
    address VARCHAR(255),
    alert BOOLEAN NOT NULL DEFAULT FALSE,
    energy_alert_threshold DOUBLE PRECISION NOT NULL DEFAULT 0,
    CONSTRAINT uk_users_email UNIQUE (email)
);