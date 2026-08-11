CREATE TABLE suppliers (
                           id UUID PRIMARY KEY,

                           user_id UUID NOT NULL UNIQUE,

                           business_name VARCHAR(150) NOT NULL,

                           registration_number VARCHAR(100),

                           business_type VARCHAR(50),

                           description TEXT,

                           phone VARCHAR(30),

                           email VARCHAR(150),

                           website VARCHAR(255),

                           logo_url VARCHAR(500),

                           status VARCHAR(30) NOT NULL DEFAULT 'PENDING',

                           verification_status VARCHAR(30)
                               NOT NULL DEFAULT 'UNVERIFIED',

                           rating DOUBLE PRECISION
                               NOT NULL DEFAULT 0.0,

                           total_orders BIGINT
                               NOT NULL DEFAULT 0,

                           created_at TIMESTAMP WITH TIME ZONE
                               NOT NULL,

                           updated_at TIMESTAMP WITH TIME ZONE
                               NOT NULL
);


CREATE INDEX idx_supplier_business_name
    ON suppliers (business_name);


CREATE INDEX idx_supplier_status
    ON suppliers (status);


CREATE INDEX idx_supplier_verification_status
    ON suppliers (verification_status);
