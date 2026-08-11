CREATE TABLE drivers (

                         id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),

                         courier_id UUID NOT NULL,

                         first_name VARCHAR(100) NOT NULL,
                         last_name VARCHAR(100) NOT NULL,

                         email VARCHAR(255),

                         phone_number VARCHAR(50),

                         license_number VARCHAR(100),

                         national_id VARCHAR(100),

                         status VARCHAR(50),

                         available BOOLEAN DEFAULT TRUE,

                         rating DECIMAL(3,2),

                         created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

                         updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

                         CONSTRAINT fk_driver_courier
                             FOREIGN KEY (courier_id)
                                 REFERENCES couriers(id)
                                 ON DELETE CASCADE
);