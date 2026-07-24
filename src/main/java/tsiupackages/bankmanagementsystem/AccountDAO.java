package tsiupackages.bankmanagementsystem;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AccountDAO {
    private DatabaseConnector db;

    public AccountDAO(DatabaseConnector db) {
        this.db = db;
    }

    public AccountDAO() {

    }

    public void addAccount(String id, String accountOwner, double balance) throws SQLException {
        try {
            db.openConnection();
            // account_id is auto_increment, so we don't insert it
            String sql = "INSERT INTO Accounts (accountOwner, balance) VALUES (?, ?)";
            db.setPstmt(sql);
            db.getPstmt().setString(1, accountOwner);
            db.getPstmt().setDouble(2, balance);
            db.executePstmt();
        } finally {
            db.closeConnection();
        }
    }

    public List<Account> getAllAccounts() throws SQLException {
        List<Account> list = new ArrayList<>();
        try {
            db.openConnection();
            String query = "SELECT * FROM Accounts";
            db.setPstmt(query);
            db.setRs(db.getPstmt().executeQuery());

            while (db.getRs().next()) {
                list.add(new Account(
                        String.valueOf(db.getRs().getInt("account_id")),
                        db.getRs().getString("accountOwner"),
                        db.getRs().getDouble("balance")
                ));
            }
        } finally {
            db.closeConnection();
        }
        return list;
    }

    public boolean deposit(String accountId, double amount) throws SQLException {
        try {
            db.openConnection();
            String sql = "UPDATE Accounts SET balance = balance + ? WHERE account_id = ?";
            db.setPstmt(sql);
            db.getPstmt().setDouble(1, amount);
            db.getPstmt().setInt(2, Integer.parseInt(accountId));
            int rows = db.getPstmt().executeUpdate();

            if (rows > 0) {
                logTransaction(accountId, null, amount, "Deposit");
                return true;
            }
            return false;
        } finally {
            db.closeConnection();
        }
    }

    public boolean withdraw(String accountId, double amount) throws SQLException {
        try {
            db.openConnection();
            String sql = "UPDATE Accounts SET balance = balance - ? WHERE account_id = ? AND balance >= ?";
            db.setPstmt(sql);
            db.getPstmt().setDouble(1, amount);
            db.getPstmt().setInt(2, Integer.parseInt(accountId));
            db.getPstmt().setDouble(3, amount);
            int rows = db.getPstmt().executeUpdate();

            if (rows > 0) {
                logTransaction(null, accountId, amount, "Withdrawal");
                return true;
            }
            return false;
        } finally {
            db.closeConnection();
        }
    }

    public boolean transfer(String fromAccount, String toAccount, double amount) throws SQLException {
        try {
            db.openConnection();
            db.beginTransaction();

            // Withdraw from source
            String withdrawSQL = "UPDATE Accounts SET balance = balance - ? WHERE account_id = ? AND balance >= ?";
            db.setPstmt(withdrawSQL);
            db.getPstmt().setDouble(1, amount);
            db.getPstmt().setInt(2, Integer.parseInt(fromAccount));
            db.getPstmt().setDouble(3, amount);
            int withdrawRows = db.getPstmt().executeUpdate();

            if (withdrawRows == 0) {
                db.rollbackTransaction();
                return false;
            }

            // Deposit to destination
            String depositSQL = "UPDATE Accounts SET balance = balance + ? WHERE account_id = ?";
            db.setPstmt(depositSQL);
            db.getPstmt().setDouble(1, amount);
            db.getPstmt().setInt(2, Integer.parseInt(toAccount));
            db.getPstmt().executeUpdate();

            // Log transaction - Using 'Update' as transfer type since ENUM only has Deposit, Withdrawal, Update
            logTransaction(fromAccount, toAccount, amount, "Update");

            db.commitTransaction();
            return true;
        } catch (SQLException e) {
            db.rollbackTransaction();
            throw e;
        } finally {
            db.closeConnection();
        }
    }

    private void logTransaction(String from, String to, double amount, String type) throws SQLException {
        String fromAccount = (from == null) ? null : from;
        String toAccount = (to == null) ? null : to;

        // Handle integer conversion for from_account and to_account
        Integer fromId = (fromAccount != null && !fromAccount.isEmpty()) ? Integer.parseInt(fromAccount) : null;
        Integer toId = (toAccount != null && !toAccount.isEmpty()) ? Integer.parseInt(toAccount) : null;

        String sql = "INSERT INTO Transactions (from_account, to_account, amount, tranction_type) " +
                "VALUES (?, ?, ?, ?)";
        db.setPstmt(sql);
        if (fromId != null) {
            db.getPstmt().setInt(1, fromId);
        } else {
            db.getPstmt().setNull(1, java.sql.Types.INTEGER);
        }
        if (toId != null) {
            db.getPstmt().setInt(2, toId);
        } else {
            db.getPstmt().setNull(2, java.sql.Types.INTEGER);
        }
        db.getPstmt().setDouble(3, amount);
        db.getPstmt().setString(4, type);
        db.executePstmt();
    }
}