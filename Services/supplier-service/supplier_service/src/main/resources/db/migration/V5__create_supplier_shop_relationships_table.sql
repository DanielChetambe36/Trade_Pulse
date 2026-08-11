CREATE TABLE supplier_shops (

                                id UUID PRIMARY KEY,

                                supplier_id UUID NOT NULL,

                                shop_id UUID NOT NULL,

                                status VARCHAR(30) NOT NULL DEFAULT 'PENDING',

                                preferred_supplier BOOLEAN NOT NULL DEFAULT FALSE,

                                payment_terms VARCHAR(100),

                                delivery_terms VARCHAR(255),

                                notes TEXT,

                                requested_at TIMESTAMP WITH TIME ZONE NOT NULL,

                                approved_at TIMESTAMP WITH TIME ZONE,

                                rejected_at TIMESTAMP WITH TIME ZONE,

                                created_at TIMESTAMP WITH TIME ZONE NOT NULL,

                                updated_at TIMESTAMP WITH TIME ZONE NOT NULL,


                                CONSTRAINT uk_supplier_shop
                                    UNIQUE (
                                            supplier_id,
                                            shop_id
                                        )
);


CREATE INDEX idx_supplier_shop_supplier_id
    ON supplier_shops (
                       supplier_id
        );


CREATE INDEX idx_supplier_shop_shop_id
    ON supplier_shops (
                       shop_id
        );


CREATE INDEX idx_supplier_shop_status
    ON supplier_shops (
                       status
        );