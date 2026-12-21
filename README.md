# Bank Management System

A JavaFX desktop application for managing bank accounts and recording account transactions through a MySQL database.

## Features

- Create, view, update, and delete bank accounts.
- Record deposits, withdrawals, and transfers.
- Review transaction history.
- Navigate between account and transaction management from the dashboard.

## Technology

- Java 25
- JavaFX 21
- FXML and JavaFX CSS
- MySQL with MySQL Connector/J
- Maven Wrapper

## Getting started

### Prerequisites

- JDK 25
- MySQL Server

The included Maven Wrapper handles the Maven installation.

### Configure the database

1. Copy `.env.example` to `.env`.
2. Set `DB_HOST`, `DB_PORT`, `DB_NAME`, `DB_USER`, and `DB_PASSWORD`. The database credentials must match a MySQL account on that server.
3. Initialize the schema as a MySQL administrator:

   ```cmd
   mysql -u root -p < database/schema.sql
   ```

The optional `bank_app` account statements at the end of `database/schema.sql` are comments and will not run as written. To use them, uncomment the statements, replace the password placeholder, and execute them as a MySQL administrator. Set `DB_USER=bank_app` and the matching `DB_PASSWORD` in `.env`. Database credentials are separate from application sign-in credentials.

### Run the application

From the repository folder:

```cmd
mvnw.cmd javafx:run
```

In PowerShell, use `.\mvnw.cmd javafx:run`.

### Run tests

```cmd
mvnw.cmd test
```

## Screenshots

### Accounts

<img width="944" height="516" alt="Screenshot 2026-12-20 093314" src="https://github.com/user-attachments/assets/b17ea851-fa40-4245-bbb3-450ef211689c" />

### Transactions

<img width="932" height="508" alt="Screenshot 2026-12-20 093352" src="https://github.com/user-attachments/assets/6e91db6f-599c-48ae-b3c3-a856946932e3" />

### Dashboard

<img width="945" height="521" alt="Screenshot 2026-12-20 092027" src="https://github.com/user-attachments/assets/651f8049-50e6-4741-9c5d-175afb268c85" />

## Project policies

- [Contributing](CONTRIBUTING.md)
- [Code of Conduct](CODE_OF_CONDUCT.md)
- [Security policy](SECURITY.md)
- [MIT License](LICENSE)

