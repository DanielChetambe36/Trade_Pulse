CREATE TABLE product_images (

                                id UUID PRIMARY KEY,

                                product_id UUID NOT NULL,

                                image_url VARCHAR(600) NOT NULL,

                                alt_text VARCHAR(255),

                                display_order INTEGER DEFAULT 0,

                                primary_image BOOLEAN DEFAULT FALSE,

                                created_at TIMESTAMP NOT NULL,

                                CONSTRAINT fk_image_product
                                    FOREIGN KEY(product_id)
                                        REFERENCES products(id)
                                        ON DELETE CASCADE

);