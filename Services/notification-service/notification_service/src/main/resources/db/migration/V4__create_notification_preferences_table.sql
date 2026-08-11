CREATE TABLE notification_preferences (
                                          id UUID PRIMARY KEY,

                                          user_id UUID NOT NULL UNIQUE,

                                          in_app_enabled BOOLEAN NOT NULL DEFAULT TRUE,

                                          push_enabled BOOLEAN NOT NULL DEFAULT TRUE,

                                          email_enabled BOOLEAN NOT NULL DEFAULT TRUE,

                                          sms_enabled BOOLEAN NOT NULL DEFAULT FALSE,

                                          order_notifications BOOLEAN NOT NULL DEFAULT TRUE,

                                          payment_notifications BOOLEAN NOT NULL DEFAULT TRUE,

                                          inventory_notifications BOOLEAN NOT NULL DEFAULT TRUE,

                                          promotion_notifications BOOLEAN NOT NULL DEFAULT TRUE,

                                          delivery_notifications BOOLEAN NOT NULL DEFAULT TRUE,

                                          billing_notifications BOOLEAN NOT NULL DEFAULT TRUE,

                                          security_notifications BOOLEAN NOT NULL DEFAULT TRUE,

                                          created_at TIMESTAMP WITH TIME ZONE NOT NULL
                                              DEFAULT CURRENT_TIMESTAMP,

                                          updated_at TIMESTAMP WITH TIME ZONE NOT NULL
                                              DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_notification_preferences_user
    ON notification_preferences(user_id);