CREATE TABLE product_specifications (

                                        id UUID PRIMARY KEY,

                                        product_id UUID NOT NULL,

                                        specification_key VARCHAR(255),

                                        specification_value TEXT,

                                        display_order INTEGER DEFAULT 0,

                                        CONSTRAINT fk_spec_product
                                            FOREIGN KEY(product_id)
                                                REFERENCES products(id)
                                                ON DELETE CASCADE

);