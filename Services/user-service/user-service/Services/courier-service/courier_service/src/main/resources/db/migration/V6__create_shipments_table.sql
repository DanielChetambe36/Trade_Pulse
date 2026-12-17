CREATE TABLE shipments (

                           id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),

                           courier_id UUID NOT NULL,

                           order_id UUID,

                           sender_id UUID,

                           receiver_id UUID,

                           tracking_number VARCHAR(100) NOT NULL UNIQUE,

                           sender_name VARCHAR(255) NOT NULL,

                           sender_phone VARCHAR(50),

                           sender_address TEXT,

                           recipient_name VARCHAR(255) NOT NULL,

                           recipient_phone VARCHAR(50),

                           recipient_address TEXT,

                           origin VARCHAR(255),

                           destination VARCHAR(255),

                           weight_kg NUMERIC(10,2),

                           distance_km NUMERIC(10,2),

                           shipping_cost NUMERIC(12,2),

                           shipment_type VARCHAR(50),

                           status VARCHAR(50) NOT NULL,

                           fragile BOOLEAN DEFAULT FALSE,

                           express BOOLEAN DEFAULT FALSE,

                           insurance_required BOOLEAN DEFAULT FALSE,

                           notes TEXT,

                           created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

                           updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

                           CONSTRAINT fk_shipment_courier
                               FOREIGN KEY(courier_id)
                                   REFERENCES couriers(id)
                                   ON DELETE CASCADE
);