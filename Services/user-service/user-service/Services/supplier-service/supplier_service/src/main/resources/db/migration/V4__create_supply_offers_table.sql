CREATE TABLE supply_offers (
                               id UUID PRIMARY KEY,

                               supplier_id UUID NOT NULL,

                               product_id UUID NOT NULL,

                               supplier_sku VARCHAR(100),

                               wholesale_price NUMERIC(19,4) NOT NULL,

                               currency VARCHAR(3) NOT NULL DEFAULT 'KES',

                               minimum_order_quantity INTEGER NOT NULL DEFAULT 1,

                               maximum_order_quantity INTEGER,

                               available_quantity INTEGER NOT NULL DEFAULT 0,

                               lead_time_days INTEGER NOT NULL DEFAULT 1,

                               available_for_order BOOLEAN NOT NULL DEFAULT TRUE,

                               status VARCHAR(30) NOT NULL DEFAULT 'DRAFT',

                               supplier_notes TEXT,

                               valid_from TIMESTAMP WITH TIME ZONE,

                               valid_until TIMESTAMP WITH TIME ZONE,

                               created_at TIMESTAMP WITH TIME ZONE NOT NULL,

                               updated_at TIMESTAMP WITH TIME ZONE NOT NULL,

                               CONSTRAINT uk_supply_offer_supplier_product
                                   UNIQUE (
                                           supplier_id,
                                           product_id
                                       )
);


CREATE INDEX idx_supply_offer_supplier_id
    ON supply_offers (supplier_id);


CREATE INDEX idx_supply_offer_product_id
    ON supply_offers (product_id);


CREATE INDEX idx_supply_offer_status
    ON supply_offers (status);


CREATE INDEX idx_supply_offer_supplier_product
    ON supply_offers (
                      supplier_id,
                      product_id
        );