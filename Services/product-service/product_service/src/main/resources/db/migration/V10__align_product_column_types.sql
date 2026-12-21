
-- ==========================================================
-- V10: ALIGN PRODUCT COLUMN TYPES WITH JAVA ENTITY
-- ==========================================================

-- Convert total_reviews from INTEGER to BIGINT
ALTER TABLE products
ALTER COLUMN total_reviews TYPE BIGINT
    USING total_reviews::BIGINT;

-- Convert total_sales from INTEGER to BIGINT
ALTER TABLE products
ALTER COLUMN total_sales TYPE BIGINT
    USING total_sales::BIGINT;

-- Convert weight from DOUBLE PRECISION to NUMERIC(12,3)
ALTER TABLE products
ALTER COLUMN weight TYPE NUMERIC(12,3)
    USING ROUND(weight::NUMERIC, 3);
