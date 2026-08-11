ALTER TABLE supply_orders
    ADD COLUMN inventory_reservation_id UUID;

ALTER TABLE supply_orders
    ADD COLUMN stock_reserved_at TIMESTAMP WITH TIME ZONE;

ALTER TABLE supply_orders
    ADD COLUMN stock_confirmed_at TIMESTAMP WITH TIME ZONE;

CREATE INDEX idx_supply_orders_inventory_reservation
    ON supply_orders (inventory_reservation_id);