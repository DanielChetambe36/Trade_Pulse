-- ==========================================================
-- PAYMENT SESSIONS
-- ==========================================================

CREATE TABLE payment_sessions
(
    id                  UUID PRIMARY KEY,

    checkout_session_id UUID         NOT NULL UNIQUE,

    customer_id         UUID         NOT NULL,

    order_id            UUID         NOT NULL,

    amount              NUMERIC(19,2) NOT NULL,

    currency            VARCHAR(10)  NOT NULL,

    selected_method     VARCHAR(50),

    status              VARCHAR(50)  NOT NULL,

    expires_at          TIMESTAMP,

    created_at          TIMESTAMP    NOT NULL,

    updated_at          TIMESTAMP    NOT NULL
);

CREATE INDEX idx_payment_sessions_customer
    ON payment_sessions(customer_id);

CREATE INDEX idx_payment_sessions_order
    ON payment_sessions(order_id);

CREATE INDEX idx_payment_sessions_status
    ON payment_sessions(status);

-- ==========================================================
-- PAYMENTS
-- ==========================================================

CREATE TABLE payments
(
    id                     UUID PRIMARY KEY,

    payment_reference      VARCHAR(100) NOT NULL UNIQUE,

    checkout_session_id    UUID         NOT NULL,

    order_id               UUID         NOT NULL,

    customer_id            UUID         NOT NULL,

    amount                 NUMERIC(19,2) NOT NULL,

    currency               VARCHAR(10)  NOT NULL,

    payment_method         VARCHAR(50)  NOT NULL,

    provider               VARCHAR(50)  NOT NULL,

    status                 VARCHAR(50)  NOT NULL,

    transaction_reference  VARCHAR(150) UNIQUE,

    provider_reference     VARCHAR(150),

    authorization_code     VARCHAR(150),

    failure_reason         TEXT,

    paid_at                TIMESTAMP,

    created_at             TIMESTAMP NOT NULL,

    updated_at             TIMESTAMP NOT NULL,

    CONSTRAINT fk_payment_session
        FOREIGN KEY (checkout_session_id)
            REFERENCES payment_sessions(checkout_session_id)
);

CREATE INDEX idx_payments_customer
    ON payments(customer_id);

CREATE INDEX idx_payments_order
    ON payments(order_id);

CREATE INDEX idx_payments_status
    ON payments(status);

CREATE INDEX idx_payments_method
    ON payments(payment_method);

CREATE INDEX idx_payments_provider
    ON payments(provider);

-- ==========================================================
-- REFUNDS
-- ==========================================================

CREATE TABLE refunds
(
    id              UUID PRIMARY KEY,

    payment_id      UUID         NOT NULL,

    customer_id     UUID         NOT NULL,

    amount          NUMERIC(19,2) NOT NULL,

    reason          TEXT         NOT NULL,

    status          VARCHAR(50)  NOT NULL,

    requested_at    TIMESTAMP    NOT NULL,

    processed_at    TIMESTAMP,

    CONSTRAINT fk_refund_payment
        FOREIGN KEY (payment_id)
            REFERENCES payments(id)
);

CREATE INDEX idx_refunds_payment
    ON refunds(payment_id);

CREATE INDEX idx_refunds_customer
    ON refunds(customer_id);

CREATE INDEX idx_refunds_status
    ON refunds(status);