ALTER TABLE notification_deliveries
    ADD COLUMN next_attempt_at TIMESTAMP WITH TIME ZONE;

ALTER TABLE notification_deliveries
    ADD COLUMN max_attempts INTEGER NOT NULL DEFAULT 5;

CREATE INDEX idx_notification_deliveries_retry
    ON notification_deliveries(status, next_attempt_at);