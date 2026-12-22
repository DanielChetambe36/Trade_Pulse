
-- =========================================================
-- TRADEPULSE INVENTORY SERVICE
-- Migration: Create Supplier Inventory
-- =========================================================

CREATE TABLE supplier_inventory (
                                    id UUID PRIMARY KEY,

                                    supplier_id UUID NOT NULL,
                                    product_id UUID NOT NULL,

                                    quantity INTEGER NOT NULL DEFAULT 0,
                                    reserved_quantity INTEGER NOT NULL DEFAULT 0,

                                    created_at TIMESTAMP WITH TIME ZONE NOT NULL,
                                    updated_at TIMESTAMP WITH TIME ZONE NOT NULL,

                                    CONSTRAINT uk_supplier_product
                                        UNIQUE (supplier_id, product_id),

                                    CONSTRAINT chk_supplier_inventory_quantity
                                        CHECK (quantity >= 0),

                                    CONSTRAINT chk_supplier_inventory_reserved
                                        CHECK (
                                            reserved_quantity >= 0
                                                AND reserved_quantity <= quantity
                                            )
);

-- Supplier lookup
CREATE INDEX idx_supplier_inventory_supplier
    ON supplier_inventory (supplier_id);

-- Product lookup
CREATE INDEX idx_supplier_inventory_product
    ON supplier_inventory (product_id);
