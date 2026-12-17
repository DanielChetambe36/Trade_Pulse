ALTER TABLE notifications
    ADD COLUMN source_event_id UUID;

CREATE UNIQUE INDEX
    idx_notifications_source_event_id
    ON notifications(source_event_id)
    WHERE source_event_id IS NOT NULL;