CREATE TABLE processed_events (
                                  event_id UUID PRIMARY KEY,

                                  event_type VARCHAR(100) NOT NULL,

                                  source VARCHAR(100),

                                  processed_at TIMESTAMP WITH TIME ZONE NOT NULL
                                      DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_processed_events_type
    ON processed_events(event_type);

CREATE INDEX idx_processed_events_processed_at
    ON processed_events(processed_at);