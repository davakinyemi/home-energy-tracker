CREATE TABLE devices (
    id UUID PRIMARY KEY DEFAULT uuidv7(),
    name VARCHAR(255),
    type VARCHAR(50),
    location VARCHAR(255),
    user_id UUID,
    CONSTRAINT fk_devices_user
    FOREIGN KEY (user_id) REFERENCES users (id)
    ON DELETE CASCADE
);

CREATE INDEX idx_devices_user_id ON devices (user_id);
