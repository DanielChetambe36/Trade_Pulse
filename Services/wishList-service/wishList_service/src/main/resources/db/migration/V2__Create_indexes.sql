CREATE INDEX idx_wishlist_user
    ON wishlists(user_id);

CREATE INDEX idx_wishlist_item_product
    ON wishlist_items(product_id);

CREATE INDEX idx_saved_product
    ON saved_items(product_id);

CREATE INDEX idx_recently_viewed_user
    ON recently_viewed(user_id);

CREATE INDEX idx_recently_viewed_viewed_at
    ON recently_viewed(viewed_at DESC);

CREATE INDEX idx_followed_shop
    ON followed_shops(user_id);

CREATE INDEX idx_followed_brand
    ON followed_brands(user_id);