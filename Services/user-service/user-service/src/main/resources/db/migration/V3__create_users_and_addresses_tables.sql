
-- =====================================================
-- V3: CREATE USERS TABLE
-- =====================================================

CREATE TABLE users (
                       id UUID PRIMARY KEY,

                       email VARCHAR(255) NOT NULL,
                       password VARCHAR(255) NOT NULL,

                       first_name VARCHAR(255),
                       last_name VARCHAR(255),
                       phone_number VARCHAR(255),
                       username VARCHAR(255),
                       gender VARCHAR(255),
                       date_of_birth DATE,
                       location VARCHAR(255),
                       bio VARCHAR(255),
                       profile_image_url VARCHAR(255),

                       role VARCHAR(255),

                       email_verified BOOLEAN NOT NULL DEFAULT FALSE,
                       two_factor_enabled BOOLEAN NOT NULL DEFAULT FALSE,

                       verification_token VARCHAR(255),
                       password_reset_token VARCHAR(255),
                       password_reset_token_expiry TIMESTAMP WITHOUT TIME ZONE,

                       created_at TIMESTAMP WITHOUT TIME ZONE,
                       updated_at TIMESTAMP WITHOUT TIME ZONE,

                       CONSTRAINT uk_users_email UNIQUE (email)
);

-- =====================================================
-- V3: CREATE ADDRESSES TABLE
-- =====================================================

CREATE TABLE addresses (
                           id UUID PRIMARY KEY,

                           user_id UUID NOT NULL,

                           full_name VARCHAR(255) NOT NULL,
                           phone_number VARCHAR(255) NOT NULL,
                           county VARCHAR(255) NOT NULL,
                           town VARCHAR(255) NOT NULL,
                           street_address VARCHAR(255) NOT NULL,

                           landmark VARCHAR(255),
                           postal_code VARCHAR(255),

                           default_address BOOLEAN,

                           CONSTRAINT fk_addresses_user
                               FOREIGN KEY (user_id)
                                   REFERENCES users(id)
                                   ON DELETE CASCADE
);

-- =====================================================
-- INDEXES
-- =====================================================

CREATE INDEX idx_addresses_user_id
    ON addresses(user_id);
