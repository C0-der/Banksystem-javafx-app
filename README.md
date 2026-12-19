# BankSystem JavaFX App

A JavaFX-based Bank Management System designed to demonstrate core concepts of software engineering, UI/UX design, and database integration.  
This project provides a clean, modular structure for managing accounts, transactions, and dashboards in a professional desktop application.

---

## Features
- Accounts View
  - Create, Read, Update, Delete (CRUD) operations on bank accounts
  - Organized TableView with clear labels and status indicators
- Transactions View
  - Transfer and update operations with transaction logs
  - Rollback-ready design for safe operations
- Main Dashboard
  - Central navigation panel
  - Quick access to Accounts and Transactions

---

## Tech Stack
- Language: Java (JavaFX)
- Frontend: FXML, CSS (JavaFX styling)
- Backend: JavaFX Controllers, Business Logic
- Database: MySQL / PostgreSQL (configurable)
  


---

## Project Structure
Banksystem-javafx-app/
â”‚â”€â”€ src/main/java/...   # Core application code
â”‚â”€â”€ src/main/resources/ # FXML layouts
â”‚â”€â”€ pom.xml             # Maven build configuration
â”‚â”€â”€ README.md           # Project documentation
---

## Getting Started
### Prerequisites
- Java 17+
- Maven
- MySQL/PostgreSQL (optional, for persistence)

### Installation

# Clone the repository
git clone https://github.com/C0-der/Banksystem-javafx-app.git

# Navigate into the project
cd Banksystem-javafx-app

###
---
### Screenshots 
Accounts View â€“ Manage accounts with CRUD operations
<img width="949" height="251" alt="Screenshot 2026-07-24 190343" src="https://github.com/user-attachments/assets/a070296d-19ab-414a-be71-1b7f0fe5b644" />

Transactions View â€“ Track and update transactions
<img width="794" height="495" alt="Screenshot 2026-07-24 190154" src="https://github.com/user-attachments/assets/eb705dc5-e5ea-4675-83ed-2fe4eec52b6c" />

Dashboard â€“ Centralized navigation
<img width="944" height="522" alt="Screenshot 2026-07-24 190321" src="https://github.com/user-attachments/assets/b3a12273-daf4-47e6-ad25-5b1cca6535af" />

### Future Improvements
-Authentication & role-based access

-Enhanced transaction rollback

-Integration with cloud databases


### Database Setup
Copy `.env.example` to `.env`, replace the placeholder values, and load the schema:

```bash
mysql -u root -p < database/schema.sql
```

