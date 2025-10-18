-- Таблиця клієнтів
CREATE TABLE clients (
    id          BIGINT                  NOT NULL,
    first_name  CHARACTER VARYING(100)  NOT NULL,
    last_name   CHARACTER VARYING(100)  NOT NULL,
    email       CHARACTER VARYING(255)  NOT NULL UNIQUE,
    phone       CHARACTER VARYING(20),
    status      CHARACTER VARYING(20)   NOT NULL,
    created_at  TIMESTAMP               NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at  TIMESTAMP               NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Таблиця рахунків
CREATE TABLE accounts (
    id              BIGINT                  NOT NULL,
    account_number  CHARACTER VARYING(50)   NOT NULL UNIQUE,
    balance         NUMERIC(15,2)           NOT NULL DEFAULT 0.00,
    currency        CHARACTER VARYING(3)    NOT NULL DEFAULT 'UAH',
    status          CHARACTER VARYING(20)   NOT NULL,
    client_id       BIGINT                  NOT NULL,
    created_at      TIMESTAMP               NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at      TIMESTAMP               NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Таблиця кредитних карток
CREATE TABLE credit_cards (
    id                BIGINT                  NOT NULL,
    card_number       CHARACTER VARYING(20)   NOT NULL UNIQUE,
    card_holder_name  CHARACTER VARYING(200)  NOT NULL,
    expiry_date       DATE                    NOT NULL,
    cvv               CHARACTER VARYING(4)    NOT NULL,
    card_type         CHARACTER VARYING(20)   NOT NULL,
    account_id        BIGINT                  NOT NULL,
    client_id         BIGINT                  NOT NULL,
    created_at        TIMESTAMP               NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Таблиця платежів
CREATE TABLE payments (
    id                BIGINT                  NOT NULL,
    account_id        BIGINT                  NOT NULL,
    amount            NUMERIC(15,2)           NOT NULL,
    currency          CHARACTER VARYING(3)    NOT NULL DEFAULT 'UAH',
    payment_type      CHARACTER VARYING(20)   NOT NULL,
    status            CHARACTER VARYING(20)   NOT NULL,
    description       CHARACTER VARYING(500),
    recipient_account CHARACTER VARYING(50),
    created_at        TIMESTAMP               NOT NULL DEFAULT CURRENT_TIMESTAMP,
    processed_at      TIMESTAMP
);

-- Додавання первинних ключів
ALTER TABLE clients ADD PRIMARY KEY (id);
ALTER TABLE accounts ADD PRIMARY KEY (id);
ALTER TABLE credit_cards ADD PRIMARY KEY (id);
ALTER TABLE payments ADD PRIMARY KEY (id);

-- Додавання вторинних ключів
ALTER TABLE accounts
    ADD CONSTRAINT fk_account_client_id
        FOREIGN KEY (client_id) REFERENCES clients(id);

ALTER TABLE credit_cards
    ADD CONSTRAINT fk_credit_card_account_id
        FOREIGN KEY (account_id) REFERENCES accounts(id);

ALTER TABLE credit_cards
    ADD CONSTRAINT fk_credit_card_client_id
        FOREIGN KEY (client_id) REFERENCES clients(id);

ALTER TABLE payments
    ADD CONSTRAINT fk_payment_account_id
        FOREIGN KEY (account_id) REFERENCES accounts(id);

-- Додавання індексів для оптимізації запитів
CREATE INDEX idx_accounts_client_id ON accounts(client_id);
CREATE INDEX idx_credit_cards_account_id ON credit_cards(account_id);
CREATE INDEX idx_credit_cards_client_id ON credit_cards(client_id);
CREATE INDEX idx_payments_account_id ON payments(account_id);
CREATE INDEX idx_payments_created_at ON payments(created_at);
