CREATE TABLE vehicles (

                          id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),

                          courier_id UUID NOT NULL,

                          registration_number VARCHAR(100) UNIQUE,

                          vehicle_type VARCHAR(50),

                          brand VARCHAR(100),

                          model VARCHAR(100),

                          color VARCHAR(50),

                          capacity_kg DECIMAL(10,2),

                          active BOOLEAN DEFAULT TRUE,

                          created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

                          updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

                          CONSTRAINT fk_vehicle_courier
                              FOREIGN KEY (courier_id)
                                  REFERENCES couriers(id)
                                  ON DELETE CASCADE
);