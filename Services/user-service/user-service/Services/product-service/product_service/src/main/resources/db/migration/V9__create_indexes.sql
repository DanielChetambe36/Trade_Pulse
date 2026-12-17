CREATE INDEX idx_product_name
    ON products(name);

CREATE INDEX idx_product_category
    ON products(category_id);

CREATE INDEX idx_product_brand
    ON products(brand_id);

CREATE INDEX idx_product_price
    ON products(price);

CREATE INDEX idx_product_featured
    ON products(featured);

CREATE INDEX idx_product_trending
    ON products(trending);

CREATE INDEX idx_product_barcode
    ON products(barcode);

CREATE INDEX idx_product_sku
    ON products(sku);

CREATE INDEX idx_review_product
    ON product_reviews(product_id);

CREATE INDEX idx_image_product
    ON product_images(product_id);