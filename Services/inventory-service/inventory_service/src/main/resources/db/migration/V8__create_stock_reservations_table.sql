CREATE TABLE stock_reservations (
                                    id UUID PRIMARY KEY,

                                    supplier_id UUID NOT NULL,

                                    product_id UUID NOT NULL,

                                    order_id UUID NOT NULL,

                                    order_number VARCHAR(100) NOT NULL,

                                    quantity INTEGER NOT NULL,

                                    status VARCHAR(30) NOT NULL,

                                    reserved_at TIMESTAMP WITH TIME ZONE NOT NULL,

                                    confirmed_at TIMESTAMP WITH TIME ZONE,

                                    released_at TIMESTAMP WITH TIME ZONE,

                                    consumed_at TIMESTAMP WITH TIME ZONE,

                                    created_at TIMESTAMP WITH TIME ZONE NOT NULL,

                                    updated_at TIMESTAMP WITH TIME ZONE NOT NULL,

                                    CONSTRAINT chk_stock_reservation_quantity
                                        CHECK (quantity > 0),

                                    CONSTRAINT uq_stock_reservation_order_supplier_product
                                        UNIQUE (order_id, supplier_id, product_id)
);

CREATE INDEX idx_stock_reservation_supplier
    ON stock_reservations (supplier_id);

CREATE INDEX idx_stock_reservation_product
    ON stock_reservations (product_id);

CREATE INDEX idx_stock_reservation_order
    ON stock_reservations (order_id);

CREATE INDEX idx_stock_reservation_status
    ON stock_reservations (status);