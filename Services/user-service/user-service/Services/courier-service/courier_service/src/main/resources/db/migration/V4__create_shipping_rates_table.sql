CREATE TABLE shipping_rates (

                                id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),

                                name VARCHAR(150),

                                region VARCHAR(150),

                                base_price NUMERIC(12,2),

                                price_per_km NUMERIC(12,2),

                                price_per_kg NUMERIC(12,2),

                                express_multiplier NUMERIC(6,2),

                                fragile_multiplier NUMERIC(6,2),

                                oversized_multiplier NUMERIC(6,2),

                                active BOOLEAN DEFAULT TRUE,

                                created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

                                updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);