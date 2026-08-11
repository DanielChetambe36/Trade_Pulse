CREATE TABLE notification_devices (
                                      id UUID PRIMARY KEY,

                                      user_id UUID NOT NULL,

                                      device_token VARCHAR(1000) NOT NULL,

                                      platform VARCHAR(30) NOT NULL,

                                      device_name VARCHAR(255),

                                      active BOOLEAN NOT NULL DEFAULT TRUE,

                                      last_seen_at TIMESTAMP WITH TIME ZONE,

                                      created_at TIMESTAMP WITH TIME ZONE NOT NULL
                                                              DEFAULT CURRENT_TIMESTAMP,

                                      updated_at TIMESTAMP WITH TIME ZONE NOT NULL
                                                              DEFAULT CURRENT_TIMESTAMP,

                                      CONSTRAINT uk_notification_device_token
                                          UNIQUE (device_token)
);

CREATE INDEX idx_notification_devices_user
    ON notification_devices(user_id);

CREATE INDEX idx_notification_devices_active
    ON notification_devices(active);

CREATE INDEX idx_notification_devices_user_active
    ON notification_devices(user_id, active);