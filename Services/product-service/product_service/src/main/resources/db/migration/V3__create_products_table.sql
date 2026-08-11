CREATE TABLE products (

                          id UUID PRIMARY KEY,

                          producer_id UUID NOT NULL,

                          category_id UUID NOT NULL,

                          brand_id UUID,

                          name VARCHAR(255) NOT NULL,

                          sku VARCHAR(120) UNIQUE NOT NULL,

                          barcode VARCHAR(120) UNIQUE,

                          description TEXT,

                          price NUMERIC(12,2) NOT NULL,

                          stock_quantity INTEGER NOT NULL DEFAULT 0,

                          weight DOUBLE PRECISION,

                          unit VARCHAR(50),

                          condition VARCHAR(50) NOT NULL DEFAULT 'NEW',

                          status VARCHAR(50) NOT NULL DEFAULT 'DRAFT',

                          average_rating DOUBLE PRECISION NOT NULL DEFAULT 0,

                          total_reviews INTEGER NOT NULL DEFAULT 0,

                          total_sales INTEGER NOT NULL DEFAULT 0,

                          featured BOOLEAN NOT NULL DEFAULT FALSE,

                          trending BOOLEAN NOT NULL DEFAULT FALSE,

                          recommended BOOLEAN NOT NULL DEFAULT FALSE,

                          active BOOLEAN NOT NULL DEFAULT TRUE,

                          created_at TIMESTAMP NOT NULL,

                          updated_at TIMESTAMP,

                          CONSTRAINT fk_product_category
                              FOREIGN KEY (category_id)
                                  REFERENCES categories(id),

                          CONSTRAINT fk_product_brand
                              FOREIGN KEY (brand_id)
                                  REFERENCES brands(id)
);