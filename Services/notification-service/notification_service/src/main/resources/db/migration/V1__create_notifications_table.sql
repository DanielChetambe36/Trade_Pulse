CREATE TABLE notifications (
                               id UUID PRIMARY KEY,

                               user_id UUID NOT NULL,

                               title VARCHAR(150) NOT NULL,

                               message TEXT NOT NULL,

                               category VARCHAR(50) NOT NULL,

                               type VARCHAR(80) NOT NULL,

                               channel VARCHAR(30) NOT NULL,

                               reference_id UUID,

                               reference_type VARCHAR(50),

                               is_read BOOLEAN NOT NULL DEFAULT FALSE,

                               read_at TIMESTAMP WITH TIME ZONE,

                               created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,

                               updated_at TIMESTAMP WITH TIME ZONE
);


CREATE INDEX idx_notifications_user
    ON notifications (user_id);


CREATE INDEX idx_notifications_user_read
    ON notifications (user_id, is_read);


CREATE INDEX idx_notifications_category
    ON notifications (category);


CREATE INDEX idx_notifications_created_at
    ON notifications (created_at);


CREATE INDEX idx_notifications_reference
    ON notifications (reference_id);