CREATE TABLE brands (

                        id UUID PRIMARY KEY,

                        name VARCHAR(150) NOT NULL UNIQUE,

                        slug VARCHAR(200) NOT NULL UNIQUE,

                        description TEXT,

                        logo_url VARCHAR(500),

                        website VARCHAR(300),

                        active BOOLEAN NOT NULL DEFAULT TRUE,

                        created_at TIMESTAMP NOT NULL,

                        updated_at TIMESTAMP

);