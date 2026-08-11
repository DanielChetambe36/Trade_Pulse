CREATE TABLE notification_devices (
                                      id UUID PRIMARY KEY,

                                      user_id UUID NOT NULL,

                                      device_token TEXT NOT NULL UNIQUE,

                                      platform VARCHAR(20),

                                      active BOOLEAN NOT NULL DEFAULT TRUE,

                                      created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,

                                      updated_at TIMESTAMP WITH TIME ZONE
);


CREATE INDEX idx_notification_devices_user
    ON notification_devices (user_id);


CREATE UNIQUE INDEX idx_notification_devices_token
    ON notification_devices (device_token);