CREATE TABLE return_requests (

                                 id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),

                                 shipment_id UUID NOT NULL,

                                 courier_id UUID NOT NULL,

                                 order_id UUID,

                                 customer_id UUID,

                                 return_tracking_number VARCHAR(100) UNIQUE,

                                 reason TEXT,

                                 remarks TEXT,

                                 status VARCHAR(50),

                                 requested_at TIMESTAMP,

                                 approved_at TIMESTAMP,

                                 picked_up_at TIMESTAMP,

                                 completed_at TIMESTAMP,

                                 created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

                                 updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

                                 CONSTRAINT fk_return_shipment
                                     FOREIGN KEY(shipment_id)
                                         REFERENCES shipments(id),

                                 CONSTRAINT fk_return_courier
                                     FOREIGN KEY(courier_id)
                                         REFERENCES couriers(id)
);