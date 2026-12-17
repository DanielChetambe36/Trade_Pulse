
CREATE TABLE revoked_tokens (
                                id BIGSERIAL PRIMARY KEY,
                                token_id VARCHAR(255) NOT NULL,
                                expires_at TIMESTAMP WITH TIME ZONE NOT NULL,
                                revoked_at TIMESTAMP WITH TIME ZONE NOT NULL,

                                CONSTRAINT uk_revoked_token_id UNIQUE (token_id)
);

CREATE INDEX idx_revoked_tokens_expires_at
    ON revoked_tokens(expires_at);
