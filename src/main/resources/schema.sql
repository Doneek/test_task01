CREATE TABLE users (
                       identifier UUID PRIMARY KEY,
                       first_name VARCHAR(255),
                       last_name VARCHAR(255),
                       middle_name VARCHAR(255),
                       pinfl VARCHAR(50),
                       phone VARCHAR(50),
                       username VARCHAR(255) UNIQUE,
                       balance BIGINT,
                       created_at TIMESTAMP NOT NULL,
                       updated_at TIMESTAMP NOT NULL
);

CREATE INDEX username_index ON users (username);

CREATE TABLE transactions (
                              identifier UUID PRIMARY KEY,
                              amount BIGINT,
                              details VARCHAR(500),
                              type VARCHAR(50),
                              user_id UUID NOT NULL,
                              created_at TIMESTAMP NOT NULL,
                              updated_at TIMESTAMP NOT NULL,
                              CONSTRAINT fk_transactions_user FOREIGN KEY (user_id) REFERENCES users(identifier)
);
