CREATE TABLE supplier_addresses (
                                    id UUID PRIMARY KEY,

                                    supplier_id UUID NOT NULL,

                                    address_type VARCHAR(30) NOT NULL,

                                    address_line1 VARCHAR(255) NOT NULL,

                                    address_line2 VARCHAR(255),

                                    city VARCHAR(100) NOT NULL,

                                    county VARCHAR(100),

                                    country VARCHAR(100) NOT NULL,

                                    postal_code VARCHAR(30),

                                    latitude DOUBLE PRECISION,

                                    longitude DOUBLE PRECISION,

                                    contact_name VARCHAR(150),

                                    contact_phone VARCHAR(30),

                                    is_primary BOOLEAN NOT NULL DEFAULT FALSE,

                                    is_active BOOLEAN NOT NULL DEFAULT TRUE,

                                    created_at TIMESTAMP WITH TIME ZONE NOT NULL,

                                    updated_at TIMESTAMP WITH TIME ZONE NOT NULL
);


CREATE INDEX idx_supplier_address_supplier_id
    ON supplier_addresses (supplier_id);

CREATE INDEX idx_supplier_address_type
    ON supplier_addresses (address_type);

CREATE INDEX idx_supplier_address_coordinates
    ON supplier_addresses (latitude, longitude);