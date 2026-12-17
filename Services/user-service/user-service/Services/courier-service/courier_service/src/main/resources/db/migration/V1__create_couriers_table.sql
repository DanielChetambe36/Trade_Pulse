CREATE EXTENSION IF NOT EXISTS "uuid-ossp";

CREATE TABLE couriers (
                          id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),

                          business_name VARCHAR(255) NOT NULL,
                          contact_person VARCHAR(255),
                          email VARCHAR(255) NOT NULL UNIQUE,
                          phone_number VARCHAR(50),

                          license_number VARCHAR(100),
                          tax_pin VARCHAR(100),

                          status VARCHAR(50) NOT NULL,
                          verified BOOLEAN NOT NULL DEFAULT FALSE,
                          available BOOLEAN NOT NULL DEFAULT TRUE,

                          rating DECIMAL(3,2) DEFAULT 0.00,
                          total_deliveries INTEGER DEFAULT 0,

                          latitude DOUBLE PRECISION,
                          longitude DOUBLE PRECISION,

                          created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                          updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);