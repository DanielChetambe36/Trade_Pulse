CREATE TABLE announcements (
                               id UUID PRIMARY KEY,

                               title VARCHAR(150) NOT NULL,

                               message TEXT NOT NULL,

                               active BOOLEAN NOT NULL DEFAULT TRUE,

                               starts_at TIMESTAMP WITH TIME ZONE,

                               ends_at TIMESTAMP WITH TIME ZONE,

                               created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,

                               updated_at TIMESTAMP WITH TIME ZONE
);


CREATE INDEX idx_announcements_active
    ON announcements (active);


CREATE INDEX idx_announcements_created_at
    ON announcements (created_at);