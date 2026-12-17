CREATE TABLE outbox_events (

                               id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),

                               aggregate_id UUID NOT NULL,

                               aggregate_type VARCHAR(100) NOT NULL,

                               event_type VARCHAR(150) NOT NULL,

                               payload JSONB NOT NULL,

                               headers JSONB,

                               status VARCHAR(30) NOT NULL DEFAULT 'PENDING',

                               retry_count INTEGER NOT NULL DEFAULT 0,

                               error_message TEXT,

                               published_at TIMESTAMP,

                               created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_outbox_status
    ON outbox_events(status);

CREATE INDEX idx_outbox_created
    ON outbox_events(created_at);

CREATE INDEX idx_outbox_aggregate
    ON outbox_events(aggregate_id);

CREATE INDEX idx_outbox_event
    ON outbox_events(event_type);