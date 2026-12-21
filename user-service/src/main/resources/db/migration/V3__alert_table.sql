CREATE TABLE alert (
    id UUID PRIMARY KEY DEFAULT uuidv7(),
    user_id UUID,
    sent BOOLEAN NOT NULL DEFAULT FALSE,
    created_at TIMESTAMPTZ NOT NULL DEFAULT now()
);

CREATE INDEX idx_alert_user_id ON alert (user_id);
