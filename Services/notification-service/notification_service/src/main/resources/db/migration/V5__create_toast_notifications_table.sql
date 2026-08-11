CREATE TABLE toast_notifications (
                                     id UUID PRIMARY KEY,

                                     user_id UUID NOT NULL,

                                     title VARCHAR(150) NOT NULL,

                                     message TEXT NOT NULL,

                                     acknowledged BOOLEAN NOT NULL DEFAULT FALSE,

                                     acknowledged_at TIMESTAMP WITH TIME ZONE,

                                     created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,

                                     expires_at TIMESTAMP WITH TIME ZONE
);


CREATE INDEX idx_toast_notifications_user
    ON toast_notifications (user_id);


CREATE INDEX idx_toast_notifications_acknowledged
    ON toast_notifications (user_id, acknowledged);


CREATE INDEX idx_toast_notifications_created_at
    ON toast_notifications (created_at);