CREATE TABLE deliveries (

                            id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),

                            shipment_id UUID NOT NULL,

                            courier_id UUID NOT NULL,

                            driver_id UUID,

                            vehicle_id UUID,

                            status VARCHAR(50),

                            assigned_at TIMESTAMP,

                            accepted_at TIMESTAMP,

                            picked_up_at TIMESTAMP,

                            departed_at TIMESTAMP,

                            delivered_at TIMESTAMP,

                            cancelled_at TIMESTAMP,

                            cancellation_reason TEXT,

                            current_latitude DOUBLE PRECISION,

                            current_longitude DOUBLE PRECISION,

                            created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

                            updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

                            CONSTRAINT fk_delivery_shipment
                                FOREIGN KEY(shipment_id)
                                    REFERENCES shipments(id),

                            CONSTRAINT fk_delivery_driver
                                FOREIGN KEY(driver_id)
                                    REFERENCES drivers(id),

                            CONSTRAINT fk_delivery_vehicle
                                FOREIGN KEY(vehicle_id)
                                    REFERENCES vehicles(id),

                            CONSTRAINT fk_delivery_courier
                                FOREIGN KEY(courier_id)
                                    REFERENCES couriers(id)
);