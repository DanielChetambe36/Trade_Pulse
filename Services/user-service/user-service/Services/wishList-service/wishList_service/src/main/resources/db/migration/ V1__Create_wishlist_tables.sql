CREATE TABLE wishlists
(
    id          UUID PRIMARY KEY,
    user_id     UUID NOT NULL UNIQUE,
    created_at  TIMESTAMP NOT NULL,
    updated_at  TIMESTAMP NOT NULL
);

CREATE TABLE wishlist_items
(
    id                    UUID PRIMARY KEY,
    wishlist_id           UUID NOT NULL,
    product_id            UUID NOT NULL,
    quantity              INTEGER NOT NULL DEFAULT 1,
    price_alert_enabled   BOOLEAN NOT NULL DEFAULT FALSE,
    stock_alert_enabled   BOOLEAN NOT NULL DEFAULT FALSE,
    created_at            TIMESTAMP NOT NULL,

    CONSTRAINT fk_wishlist_items_wishlist
        FOREIGN KEY (wishlist_id)
            REFERENCES wishlists(id)
            ON DELETE CASCADE,

    CONSTRAINT uk_wishlist_product
        UNIQUE (wishlist_id, product_id)
);

CREATE TABLE saved_items
(
    id            UUID PRIMARY KEY,
    wishlist_id   UUID NOT NULL,
    product_id    UUID NOT NULL,
    created_at    TIMESTAMP NOT NULL,

    CONSTRAINT fk_saved_items_wishlist
        FOREIGN KEY (wishlist_id)
            REFERENCES wishlists(id)
            ON DELETE CASCADE,

    CONSTRAINT uk_saved_product
        UNIQUE (wishlist_id, product_id)
);

CREATE TABLE followed_shops
(
    id            UUID PRIMARY KEY,
    user_id       UUID NOT NULL,
    shop_id       UUID NOT NULL,
    followed_at   TIMESTAMP NOT NULL,

    CONSTRAINT uk_follow_shop
        UNIQUE (user_id, shop_id)
);

CREATE TABLE followed_brands
(
    id            UUID PRIMARY KEY,
    user_id       UUID NOT NULL,
    brand_id      UUID NOT NULL,
    followed_at   TIMESTAMP NOT NULL,

    CONSTRAINT uk_follow_brand
        UNIQUE (user_id, brand_id)
);

CREATE TABLE recently_viewed
(
    id            UUID PRIMARY KEY,
    user_id       UUID NOT NULL,
    product_id    UUID NOT NULL,
    viewed_at     TIMESTAMP NOT NULL
);