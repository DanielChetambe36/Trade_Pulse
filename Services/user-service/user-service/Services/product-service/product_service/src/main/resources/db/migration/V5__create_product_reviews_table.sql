CREATE TABLE product_reviews (

                                 id UUID PRIMARY KEY,

                                 product_id UUID NOT NULL,

                                 customer_id UUID NOT NULL,

                                 rating INTEGER NOT NULL,

                                 title VARCHAR(255),

                                 review TEXT,

                                 verified_purchase BOOLEAN DEFAULT FALSE,

                                 created_at TIMESTAMP NOT NULL,

                                 CONSTRAINT fk_review_product
                                     FOREIGN KEY(product_id)
                                         REFERENCES products(id)
                                         ON DELETE CASCADE

);