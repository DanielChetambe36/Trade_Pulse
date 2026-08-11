ALTER TABLE inventory
    ADD COLUMN reserved_quantity INTEGER NOT NULL DEFAULT 0;

ALTER TABLE inventory
    ADD CONSTRAINT chk_inventory_reserved_quantity
        CHECK (reserved_quantity >= 0);