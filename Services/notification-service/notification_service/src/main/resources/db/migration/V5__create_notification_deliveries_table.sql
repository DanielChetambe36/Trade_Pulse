CREATE TABLE notification_deliveries (
                                         id UUID PRIMARY KEY,

                                         notification_id UUID NOT NULL,

                                         user_id UUID NOT NULL,

                                         channel VARCHAR(30) NOT NULL,

                                         status VARCHAR(30) NOT NULL DEFAULT 'PENDING',

                                         attempt_count INTEGER NOT NULL DEFAULT 0,

                                         last_attempt_at TIMESTAMP WITH TIME ZONE,

                                         delivered_at TIMESTAMP WITH TIME ZONE,

                                         failure_reason VARCHAR(1000),

                                         created_at TIMESTAMP WITH TIME ZONE NOT NULL
                                             DEFAULT CURRENT_TIMESTAMP,

                                         updated_at TIMESTAMP WITH TIME ZONE NOT NULL
                                             DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_notification_deliveries_notification
    ON notification_deliveries(notification_id);

CREATE INDEX idx_notification_deliveries_status
    ON notification_deliveries(status);

CREATE INDEX idx_notification_deliveries_channel
    ON notification_deliveries(channel);

CREATE INDEX idx_notification_deliveries_user
    ON notification_deliveries(user_id);