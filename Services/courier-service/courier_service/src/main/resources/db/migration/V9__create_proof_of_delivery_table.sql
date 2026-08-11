CREATE TABLE proof_of_delivery (

                                   id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),

                                   delivery_id UUID NOT NULL UNIQUE,

                                   recipient_name VARCHAR(255),

                                   recipient_phone VARCHAR(50),

                                   otp_code VARCHAR(10),

                                   otp_verified BOOLEAN DEFAULT FALSE,

                                   signature_url TEXT,

                                   photo_url TEXT,

                                   latitude DOUBLE PRECISION,

                                   longitude DOUBLE PRECISION,

                                   delivered_at TIMESTAMP,

                                   created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

                                   updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

                                   CONSTRAINT fk_pod_delivery
                                       FOREIGN KEY(delivery_id)
                                           REFERENCES deliveries(id)
                                           ON DELETE CASCADE
);