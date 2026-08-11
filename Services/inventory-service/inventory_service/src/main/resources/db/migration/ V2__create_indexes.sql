CREATE INDEX idx_inventory_product
    ON inventory(product_id);

CREATE INDEX idx_inventory_shop
    ON inventory(shop_id);

CREATE INDEX idx_inventory_status
    ON inventory(status);

CREATE INDEX idx_inventory_quantity
    ON inventory(quantity);

CREATE INDEX idx_inventory_low_stock
    ON inventory(reorder_level);

CREATE INDEX idx_stock_inventory
    ON stock_movements(inventory_id);

CREATE INDEX idx_stock_created
    ON stock_movements(created_at);

CREATE INDEX idx_stock_type
    ON stock_movements(movement_type);