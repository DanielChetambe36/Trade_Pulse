CREATE TABLE coverage_areas (

                                id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),

                                courier_id UUID NOT NULL,

                                county VARCHAR(100),

                                town VARCHAR(100),

                                zone VARCHAR(100),

                                postal_code VARCHAR(20),

                                minimum_delivery_radius_km DOUBLE PRECISION,

                                maximum_delivery_radius_km DOUBLE PRECISION,

                                supports_express_delivery BOOLEAN DEFAULT FALSE,

                                supports_same_day_delivery BOOLEAN DEFAULT FALSE,

                                active BOOLEAN DEFAULT TRUE,

                                created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

                                updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

                                CONSTRAINT fk_coverage_courier
                                    FOREIGN KEY (courier_id)
                                        REFERENCES couriers(id)
                                        ON DELETE CASCADE
);