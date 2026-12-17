
CREATE TABLE supply_orders (

    /*
     * ==========================================================
     * PRIMARY KEY
     * ==========================================================
     */

    id UUID PRIMARY KEY,


    /*
     * ==========================================================
     * IDENTIFIERS
     * ==========================================================
     */

    order_number VARCHAR(50) NOT NULL,

    supplier_id UUID NOT NULL,

    shop_id UUID NOT NULL,

    supply_offer_id UUID NOT NULL,

    product_id UUID NOT NULL,


    /*
     * ==========================================================
     * QUANTITY
     * ==========================================================
     */

    quantity INTEGER NOT NULL,

    fulfilled_quantity INTEGER NOT NULL DEFAULT 0,


    /*
     * ==========================================================
     * PRICING
     * ==========================================================
     */

    unit_price NUMERIC(19, 4) NOT NULL,

    subtotal NUMERIC(19, 4) NOT NULL,

    shipping_cost NUMERIC(19, 4) DEFAULT 0,

    total_amount NUMERIC(19, 4) NOT NULL,


    /*
     * ==========================================================
     * INVENTORY RESERVATION
     * ==========================================================
     */

    inventory_reservation_id UUID,

    stock_reserved_at TIMESTAMP WITH TIME ZONE,

    stock_confirmed_at TIMESTAMP WITH TIME ZONE,


    /*
     * ==========================================================
     * STATUS
     * ==========================================================
     *
     * Java:
     *
     * @Enumerated(EnumType.STRING)
     *
     * Therefore PostgreSQL stores the enum as VARCHAR.
     */

    status VARCHAR(30) NOT NULL DEFAULT 'PENDING',


    /*
     * ==========================================================
     * DELIVERY
     * ==========================================================
     */

    expected_delivery_date TIMESTAMP WITH TIME ZONE,

    shipped_at TIMESTAMP WITH TIME ZONE,

    delivered_at TIMESTAMP WITH TIME ZONE,

    completed_at TIMESTAMP WITH TIME ZONE,

    cancelled_at TIMESTAMP WITH TIME ZONE,


    /*
     * ==========================================================
     * AUDIT
     * ==========================================================
     */

    created_at TIMESTAMP WITH TIME ZONE NOT NULL
        DEFAULT CURRENT_TIMESTAMP,

    updated_at TIMESTAMP WITH TIME ZONE NOT NULL
        DEFAULT CURRENT_TIMESTAMP,


    /*
     * ==========================================================
     * CONSTRAINTS
     * ==========================================================
     */

    CONSTRAINT uk_supply_orders_order_number
        UNIQUE (order_number),

    CONSTRAINT chk_supply_orders_quantity
        CHECK (quantity > 0),

    CONSTRAINT chk_supply_orders_fulfilled_quantity
        CHECK (
            fulfilled_quantity >= 0
            AND fulfilled_quantity <= quantity
        ),

    CONSTRAINT chk_supply_orders_unit_price
        CHECK (unit_price >= 0),

    CONSTRAINT chk_supply_orders_subtotal
        CHECK (subtotal >= 0),

    CONSTRAINT chk_supply_orders_shipping_cost
        CHECK (
            shipping_cost IS NULL
            OR shipping_cost >= 0
        ),

    CONSTRAINT chk_supply_orders_total_amount
        CHECK (total_amount >= 0),

    CONSTRAINT chk_supply_orders_status
        CHECK (
            status IN (
                'DRAFT',
                'PENDING',
                'CONFIRMED',
                'REJECTED',
                'PROCESSING',
                'SHIPPED',
                'DELIVERED',
                'COMPLETED',
                'CANCELLED'
            )
        )
);


/*
 * ==========================================================
 * INDEXES
 * ==========================================================
 */

CREATE INDEX idx_supply_orders_supplier
    ON supply_orders(supplier_id);

CREATE INDEX idx_supply_orders_shop
    ON supply_orders(shop_id);

CREATE INDEX idx_supply_orders_offer
    ON supply_orders(supply_offer_id);

CREATE INDEX idx_supply_orders_status
    ON supply_orders(status);
