CREATE TABLE supplier_documents (
                                    id UUID PRIMARY KEY,

                                    supplier_id UUID NOT NULL,

                                    document_type VARCHAR(50) NOT NULL,

                                    document_name VARCHAR(255) NOT NULL,

                                    document_url VARCHAR(1000) NOT NULL,

                                    document_number VARCHAR(150),

                                    verification_status VARCHAR(30)
                                        NOT NULL DEFAULT 'PENDING',

                                    rejection_reason TEXT,

                                    verified_by UUID,

                                    verified_at TIMESTAMP WITH TIME ZONE,

                                    issued_at TIMESTAMP WITH TIME ZONE,

                                    expires_at TIMESTAMP WITH TIME ZONE,

                                    created_at TIMESTAMP WITH TIME ZONE NOT NULL,

                                    updated_at TIMESTAMP WITH TIME ZONE NOT NULL
);


CREATE INDEX idx_supplier_document_supplier_id
    ON supplier_documents (supplier_id);


CREATE INDEX idx_supplier_document_status
    ON supplier_documents (verification_status);