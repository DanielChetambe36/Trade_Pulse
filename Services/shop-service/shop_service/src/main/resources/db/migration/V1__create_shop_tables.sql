CREATE TABLE shops (
   id BIGSERIAL PRIMARY KEY,
   owner_id BIGINT NOT NULL,
   shop_name VARCHAR(150) NOT NULL UNIQUE,
   description VARCHAR(500),
   email VARCHAR(255) NOT NULL UNIQUE,
   password VARCHAR(255) NOT NULL UNIQUE,
   phone VARCHAR(255) NOT NULL UNIQUE,
   logo_url VARCHAR(255),
   banner_url VARCHAR(255),
   category VARCHAR(255) NOT NULL,
   business_registration_number VARCHAR(255) UNIQUE,
   tax_pin VARCHAR(255) UNIQUE,
   rating NUMERIC(3,2) NOT NULL DEFAULT 0,
   total_reviews INTEGER NOT NULL DEFAULT 0,
   latitude DOUBLE PRECISION NOT NULL,
   longitude DOUBLE PRECISION NOT NULL,
   status VARCHAR(50) NOT NULL,
   verified BOOLEAN NOT NULL DEFAULT FALSE,
   active BOOLEAN NOT NULL DEFAULT TRUE,
   deleted BOOLEAN NOT NULL DEFAULT FALSE,
   created_at TIMESTAMP,
   updated_at TIMESTAMP
);

CREATE TABLE shop_addresses (
    id BIGSERIAL PRIMARY KEY,
    shop_id BIGINT NOT NULL UNIQUE,
    county VARCHAR(150) NOT NULL,
    sub_county VARCHAR(150) NOT NULL,
    ward VARCHAR(150) NOT NULL,
    street VARCHAR(255) NOT NULL,
    building VARCHAR(255),
    floor VARCHAR(50),
    room_number VARCHAR(50),
    postal_code VARCHAR(20),
    latitude DOUBLE PRECISION NOT NULL,
    longitude DOUBLE PRECISION NOT NULL,
    primary_address BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP,
    updated_at TIMESTAMP,
    CONSTRAINT fk_shop_address_shop
        FOREIGN KEY (shop_id)
            REFERENCES shops(id)
            ON DELETE CASCADE
);

CREATE TABLE shop_verifications (
    id BIGSERIAL PRIMARY KEY,
    shop_id BIGINT NOT NULL UNIQUE,
    status VARCHAR(50) NOT NULL,
    business_registration_number VARCHAR(255) NOT NULL,
    tax_pin VARCHAR(255) NOT NULL,
    owner_identification_number VARCHAR(255),
    reviewed_by BIGINT,
    review_comments VARCHAR(1000),
    submitted_at TIMESTAMP,
    reviewed_at TIMESTAMP,
    created_at TIMESTAMP,
    updated_at TIMESTAMP,
    CONSTRAINT fk_shop_verification_shop
        FOREIGN KEY (shop_id)
            REFERENCES shops(id)
            ON DELETE CASCADE
);

CREATE TABLE shop_operating_hours (
  id BIGSERIAL PRIMARY KEY,
  shop_id BIGINT NOT NULL,
  day_of_week VARCHAR(20) NOT NULL,
  opening_time TIME NOT NULL,
  closing_time TIME NOT NULL,
  open BOOLEAN NOT NULL DEFAULT TRUE,
  twenty_four_hours BOOLEAN NOT NULL DEFAULT FALSE,
  created_at TIMESTAMP,
  updated_at TIMESTAMP,
  CONSTRAINT fk_shop_operating_hours_shop
      FOREIGN KEY (shop_id)
          REFERENCES shops(id)
          ON DELETE CASCADE,
  CONSTRAINT uk_shop_day UNIQUE (shop_id, day_of_week)
);

CREATE TABLE shop_documents (
    id BIGSERIAL PRIMARY KEY,
    shop_id BIGINT NOT NULL,
    verification_id BIGINT,
    document_type VARCHAR(50) NOT NULL,
    file_name VARCHAR(255) NOT NULL,
    original_file_name VARCHAR(255) NOT NULL,
    file_url VARCHAR(255) NOT NULL,
    content_type VARCHAR(255) NOT NULL,
    file_size BIGINT,
    status VARCHAR(50) DEFAULT 'PENDING',
    reviewed_by BIGINT,
    review_comment VARCHAR(1000),
    uploaded_at TIMESTAMP,
    reviewed_at TIMESTAMP,
    created_at TIMESTAMP,
    updated_at TIMESTAMP,
    CONSTRAINT fk_shop_document_shop
    FOREIGN KEY (shop_id)
        REFERENCES shops(id)
        ON DELETE CASCADE,
    CONSTRAINT fk_shop_document_verification
    FOREIGN KEY (verification_id)
        REFERENCES shop_verifications(id)
        ON DELETE SET NULL
);