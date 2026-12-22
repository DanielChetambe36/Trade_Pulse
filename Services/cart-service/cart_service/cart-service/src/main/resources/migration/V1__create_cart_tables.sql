
-- =========================================================
-- TRADEPULSE CART SERVICE
-- Migration: V1 - Create Cart Tables
-- Database: PostgreSQL
-- =========================================================

-- =========================================================
-- 1. CARTS TABLE
-- =========================================================

CREATE TABLE carts (
                       id UUID PRIMARY KEY,

                       user_id UUID,

                       guest_token VARCHAR(255) UNIQUE,

                       subtotal NUMERIC(19, 2) NOT NULL DEFAULT 0.00,
                       discount NUMERIC(19, 2) NOT NULL DEFAULT 0.00,
                       shipping_cost NUMERIC(19, 2) NOT NULL DEFAULT 0.00,
                       tax NUMERIC(19, 2) NOT NULL DEFAULT 0.00,
                       total NUMERIC(19, 2) NOT NULL DEFAULT 0.00,

                       checked_out BOOLEAN NOT NULL DEFAULT FALSE,
                       active BOOLEAN NOT NULL DEFAULT TRUE,

                       created_at TIMESTAMP WITHOUT TIME ZONE NOT NULL,
                       updated_at TIMESTAMP WITHOUT TIME ZONE NOT NULL
);

-- =========================================================
-- 2. CART ITEMS TABLE
-- =========================================================

CREATE TABLE cart_items (
                            id UUID PRIMARY KEY,

                            cart_id UUID NOT NULL,

                            product_id UUID NOT NULL,
                            shop_id UUID NOT NULL,
                            seller_id UUID NOT NULL,

                            product_name VARCHAR(255) NOT NULL,
                            sku VARCHAR(255),
                            image_url VARCHAR(255),

                            unit_price NUMERIC(19, 2) NOT NULL,
                            quantity INTEGER NOT NULL,
                            subtotal NUMERIC(19, 2) NOT NULL,

                            available BOOLEAN NOT NULL DEFAULT TRUE,

                            variant VARCHAR(255),

                            created_at TIMESTAMP WITHOUT TIME ZONE NOT NULL,
                            updated_at TIMESTAMP WITHOUT TIME ZONE NOT NULL,

                            CONSTRAINT fk_cart_items_cart
                                FOREIGN KEY (cart_id)
                                    REFERENCES carts(id)
                                    ON DELETE CASCADE,

                            CONSTRAINT chk_cart_item_quantity
                                CHECK (quantity > 0)
);

-- =========================================================
-- 3. COUPONS TABLE
-- =========================================================

CREATE TABLE coupons (
                         id UUID PRIMARY KEY,

                         promotion_id UUID,

                         code VARCHAR(255) NOT NULL UNIQUE,

                         name VARCHAR(255) NOT NULL,

                         discount_type VARCHAR(255) NOT NULL,

                         discount_value NUMERIC(19, 2) NOT NULL,

                         cart_id UUID UNIQUE,

                         applied_discount NUMERIC(19, 2) NOT NULL,

                         valid BOOLEAN NOT NULL DEFAULT TRUE,

                         applied_at TIMESTAMP WITHOUT TIME ZONE NOT NULL,

                         CONSTRAINT fk_coupons_cart
                             FOREIGN KEY (cart_id)
                                 REFERENCES carts(id)
                                 ON DELETE CASCADE,

                         CONSTRAINT chk_coupon_discount_type
                             CHECK (discount_type IN ('FIXED', 'PERCENTAGE', 'FREE_SHIPPING'))
);

-- =========================================================
-- 4. INDEXES
-- =========================================================

-- Cart indexes
CREATE INDEX idx_carts_user_id
    ON carts(user_id);

CREATE INDEX idx_carts_active
    ON carts(active);

CREATE INDEX idx_carts_checked_out
    ON carts(checked_out);

-- Cart item indexes
CREATE INDEX idx_cart_items_cart_id
    ON cart_items(cart_id);

CREATE INDEX idx_cart_items_product_id
    ON cart_items(product_id);

CREATE INDEX idx_cart_items_shop_id
    ON cart_items(shop_id);

CREATE INDEX idx_cart_items_seller_id
    ON cart_items(seller_id);

-- Coupon indexes
CREATE INDEX idx_coupons_promotion_id
    ON coupons(promotion_id);
