CREATE DATABASE IF NOT EXISTS bankmanagementsystem
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE bankmanagementsystem;

CREATE TABLE IF NOT EXISTS Accounts (
    account_id INT UNSIGNED NOT NULL AUTO_INCREMENT,
    accountOwner VARCHAR(255) NOT NULL,
    balance DECIMAL(15, 2) NOT NULL DEFAULT 0.00,
    PRIMARY KEY (account_id),
    CONSTRAINT chk_accounts_balance CHECK (balance >= 0)
);

CREATE TABLE IF NOT EXISTS Transactions (
    transaction_id INT UNSIGNED NOT NULL AUTO_INCREMENT,
    from_account INT UNSIGNED NULL,
    to_account INT UNSIGNED NULL,
    amount DECIMAL(15, 2) NOT NULL,
    tranction_type ENUM('Deposit', 'Withdrawal', 'Update') NOT NULL,
    date TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (transaction_id),
    CONSTRAINT fk_transactions_from_account
        FOREIGN KEY (from_account) REFERENCES Accounts(account_id)
        ON UPDATE CASCADE ON DELETE SET NULL,
    CONSTRAINT fk_transactions_to_account
        FOREIGN KEY (to_account) REFERENCES Accounts(account_id)
        ON UPDATE CASCADE ON DELETE SET NULL,
    CONSTRAINT chk_transactions_amount CHECK (amount >= 0)
);
