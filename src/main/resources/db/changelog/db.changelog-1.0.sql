CREATE TABLE users (
    keycloak_login VARCHAR(64) PRIMARY KEY,
    sub_type VARCHAR(16) NOT NULL,
    expiry_date DATE,

    CONSTRAINT chk_sub_type CHECK (sub_type IN ('PAID', 'FREE'))
);