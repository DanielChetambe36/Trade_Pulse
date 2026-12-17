CREATE TABLE inventory (

                           id UUID PRIMARY KEY,

                           product_id UUID NOT NULL,

                           shop_id UUID NOT NULL,

                           quantity INTEGER NOT NULL DEFAULT 0,

                           reserved_quantity INTEGER NOT NULL DEFAULT 0,

                           selling_price NUMERIC(12,2) NOT NULL,

                           cost_price NUMERIC(12,2) NOT NULL,

                           reorder_level INTEGER NOT NULL DEFAULT 10,

                           warehouse_location VARCHAR(100),

                           status VARCHAR(30) NOT NULL,

                           created_at TIMESTAMP NOT NULL,

                           updated_at TIMESTAMP NOT NULL,

                           CONSTRAINT uk_inventory_shop_product
                               UNIQUE(shop_id, product_id)

);

CREATE TABLE stock_movements (

                                 id UUID PRIMARY KEY,

                                 inventory_id UUID NOT NULL,

                                 movement_type VARCHAR(40) NOT NULL,

                                 quantity INTEGER NOT NULL,

                                 reason VARCHAR(255),

                                 performed_by UUID,

                                 reference VARCHAR(100),

                                 created_at TIMESTAMP NOT NULL

);