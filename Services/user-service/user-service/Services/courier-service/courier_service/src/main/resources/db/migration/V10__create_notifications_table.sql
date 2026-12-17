CREATE TABLE notifications (

                               id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),

                               courier_id UUID NOT NULL,

                               title VARCHAR(255) NOT NULL,

                               message TEXT,

                               type VARCHAR(50),

                               read BOOLEAN DEFAULT FALSE,

                               read_at TIMESTAMP,

                               created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

                               CONSTRAINT fk_notification_courier
                                   FOREIGN KEY(courier_id)
                                       REFERENCES couriers(id)
                                       ON DELETE CASCADE
);