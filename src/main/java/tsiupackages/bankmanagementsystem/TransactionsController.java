package tsiupackages.bankmanagementsystem;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.Node;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.fxml.FXMLLoader;
import java.io.IOException;
import java.sql.ResultSet;
import java.sql.SQLException;

public class TransactionsController {

    private final AccountDAO dao = new AccountDAO(HelloApplication.DB);

    @FXML private TextField fromField, toField, amountField;
    @FXML private TextField depositaccountField, depositamountField;
    @FXML private TextField withdrawalaccountField, withdrawalamountField;
    @FXML private TextField transactionidField, transactiontypeField, newamountField;
    @FXML private TableView<Transaction> transactionsTable;
    @FXML private TableColumn<Transaction, Integer> transactionidColumn;
    @FXML private TableColumn<Transaction, String> fromaccountColumn, toaccountColumn, transactiontypeColumn;
    @FXML private TableColumn<Transaction, Double> amountColumn;
    @FXML private TableColumn<Transaction, String> dateColumn;
    @FXML private Label lbl13;
    @FXML private Button accountsBtn, menuBtn;

    @FXML
    public void initialize() {
        transactionidColumn.setCellValueFactory(cell -> cell.getValue().transactionIdProperty().asObject());
        fromaccountColumn.setCellValueFactory(cell -> cell.getValue().fromAccountProperty());
        toaccountColumn.setCellValueFactory(cell -> cell.getValue().toAccountProperty());
        transactiontypeColumn.setCellValueFactory(cell -> cell.getValue().transactionTypeProperty());
        amountColumn.setCellValueFactory(cell -> cell.getValue().amountProperty().asObject());
        dateColumn.setCellValueFactory(cell -> cell.getValue().dateProperty());

        loadTransactions();
    }

    private void loadTransactions() {
        ObservableList<Transaction> data = FXCollections.observableArrayList();
        try {
            HelloApplication.DB.openConnection();
            String sql = "SELECT * FROM Transactions ORDER BY transaction_id DESC";
            HelloApplication.DB.display(sql);
            ResultSet rs = HelloApplication.DB.getRs();

            int count = 0;
            while (rs.next()) {
                count++;
                // Handle null values properly
                String fromAccount = rs.getString("from_account");
                String toAccount = rs.getString("to_account");
                String date = rs.getString("date");

                data.add(new Transaction(
                        rs.getInt("transaction_id"),
                        (fromAccount != null && !rs.wasNull()) ? String.valueOf(rs.getInt("from_account")) : "",
                        (toAccount != null && !rs.wasNull()) ? String.valueOf(rs.getInt("to_account")) : "",
                        rs.getString("tranction_type") != null ? rs.getString("tranction_type") : "",
                        rs.getDouble("amount"),
                        date != null ? date : ""
                ));
            }

            HelloApplication.DB.closeConnection();
            transactionsTable.setItems(data);

            // Update status with count
            lbl13.setText("Status: Loaded " + count + " transactions");

            if (count == 0) {
                lbl13.setText("Status: No transactions found. Perform a deposit, withdrawal, or transfer to see them here.");
            }

        } catch (SQLException e) {
            lbl13.setText("Error loading transactions: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @FXML
    private void handleDeposit() {
        try {
            String accountId = depositaccountField.getText().trim();
            String amountText = depositamountField.getText().trim();

            if (accountId.isEmpty() || amountText.isEmpty()) {
                lbl13.setText("Please enter both Account ID and Amount");
                return;
            }

            double amount = Double.parseDouble(amountText);
            if (amount <= 0) {
                lbl13.setText("Amount must be greater than 0");
                return;
            }

            boolean success = dao.deposit(accountId, amount);
            if (success) {
                lbl13.setText("Deposit successful! Amount: LSL " + amount + " added to account " + accountId);
                depositaccountField.clear();
                depositamountField.clear();
                loadTransactions(); // Reload to show new transaction
                refreshAccountsTable();
            } else {
                lbl13.setText("Deposit failed: Account not found");
            }
        } catch (NumberFormatException e) {
            lbl13.setText("Invalid amount format");
        } catch (SQLException e) {
            lbl13.setText("Deposit failed: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @FXML
    private void handleCancelDeposit() {
        depositaccountField.clear();
        depositamountField.clear();
        lbl13.setText("Deposit cancelled");
    }

    @FXML
    private void handleWithdraw() {
        try {
            String accountId = withdrawalaccountField.getText().trim();
            String amountText = withdrawalamountField.getText().trim();

            if (accountId.isEmpty() || amountText.isEmpty()) {
                lbl13.setText("Please enter both Account ID and Amount");
                return;
            }

            double amount = Double.parseDouble(amountText);
            if (amount <= 0) {
                lbl13.setText("Amount must be greater than 0");
                return;
            }

            boolean success = dao.withdraw(accountId, amount);
            if (success) {
                lbl13.setText("Withdrawal successful! Amount: LSL " + amount + " withdrawn from account " + accountId);
                withdrawalaccountField.clear();
                withdrawalamountField.clear();
                loadTransactions(); // Reload to show new transaction
                refreshAccountsTable();
            } else {
                lbl13.setText("Withdrawal failed: Insufficient funds or account not found");
            }
        } catch (NumberFormatException e) {
            lbl13.setText("Invalid amount format");
        } catch (SQLException e) {
            lbl13.setText("Withdrawal failed: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @FXML
    private void handleCancelWithdraw() {
        withdrawalaccountField.clear();
        withdrawalamountField.clear();
        lbl13.setText("Withdrawal cancelled");
    }

    @FXML
    private void handleTransfer() {
        try {
            String fromAcc = fromField.getText().trim();
            String toAcc = toField.getText().trim();
            String amountText = amountField.getText().trim();

            if (fromAcc.isEmpty() || toAcc.isEmpty() || amountText.isEmpty()) {
                lbl13.setText("Please fill all transfer fields");
                return;
            }

            double amount = Double.parseDouble(amountText);
            if (amount <= 0) {
                lbl13.setText("Amount must be greater than 0");
                return;
            }

            boolean success = dao.transfer(fromAcc, toAcc, amount);
            if (success) {
                lbl13.setText("Transfer successful! LSL " + amount + " transferred from " + fromAcc + " to " + toAcc);
                fromField.clear();
                toField.clear();
                amountField.clear();
                loadTransactions(); // Reload to show new transaction
                refreshAccountsTable();
            } else {
                lbl13.setText("Transfer failed: Insufficient funds or account not found");
            }
        } catch (NumberFormatException e) {
            lbl13.setText("Invalid amount format");
        } catch (SQLException e) {
            lbl13.setText("Transfer failed: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @FXML
    private void handleUpdate() {
        try {
            String transId = transactionidField.getText().trim();
            String newType = transactiontypeField.getText().trim();
            String newAmountText = newamountField.getText().trim();

            if (transId.isEmpty()) {
                lbl13.setText("Please enter Transaction ID");
                return;
            }

            HelloApplication.DB.openConnection();
            int updates = 0;

            if (!newType.isEmpty()) {
                String sql = "UPDATE Transactions SET tranction_type = ? WHERE transaction_id = ?";
                HelloApplication.DB.setPstmt(sql);
                HelloApplication.DB.getPstmt().setString(1, newType);
                HelloApplication.DB.getPstmt().setInt(2, Integer.parseInt(transId));
                updates += HelloApplication.DB.getPstmt().executeUpdate();
            }

            if (!newAmountText.isEmpty()) {
                double newAmount = Double.parseDouble(newAmountText);
                String sql = "UPDATE Transactions SET amount = ? WHERE transaction_id = ?";
                HelloApplication.DB.setPstmt(sql);
                HelloApplication.DB.getPstmt().setDouble(1, newAmount);
                HelloApplication.DB.getPstmt().setInt(2, Integer.parseInt(transId));
                updates += HelloApplication.DB.getPstmt().executeUpdate();
            }

            HelloApplication.DB.closeConnection();

            if (updates > 0) {
                lbl13.setText("Transaction updated successfully (" + updates + " field(s) updated)");
                transactionidField.clear();
                transactiontypeField.clear();
                newamountField.clear();
                loadTransactions();
            } else {
                lbl13.setText("No updates made. Transaction ID not found or no changes provided.");
            }
        } catch (NumberFormatException e) {
            lbl13.setText("Invalid Transaction ID or Amount");
        } catch (SQLException e) {
            lbl13.setText("Update failed: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @FXML
    private void handleDeleteRecord() {
        try {
            String transId = transactionidField.getText().trim();
            if (transId.isEmpty()) {
                lbl13.setText("Please enter Transaction ID to delete");
                return;
            }

            Alert confirmAlert = new Alert(Alert.AlertType.CONFIRMATION);
            confirmAlert.setTitle("Confirm Delete");
            confirmAlert.setHeaderText("Delete Transaction");
            confirmAlert.setContentText("Are you sure you want to delete transaction #" + transId + "?");

            confirmAlert.showAndWait().ifPresent(response -> {
                if (response == ButtonType.OK) {
                    try {
                        HelloApplication.DB.openConnection();
                        String sql = "DELETE FROM Transactions WHERE transaction_id = ?";
                        HelloApplication.DB.setPstmt(sql);
                        HelloApplication.DB.getPstmt().setInt(1, Integer.parseInt(transId));
                        int rows = HelloApplication.DB.getPstmt().executeUpdate();
                        HelloApplication.DB.closeConnection();

                        if (rows > 0) {
                            lbl13.setText("Transaction deleted successfully");
                            transactionidField.clear();
                            transactiontypeField.clear();
                            newamountField.clear();
                            loadTransactions();
                        } else {
                            lbl13.setText("Transaction ID not found");
                        }
                    } catch (SQLException e) {
                        lbl13.setText("Delete failed: " + e.getMessage());
                        e.printStackTrace();
                    }
                }
            });
        } catch (NumberFormatException e) {
            lbl13.setText("Invalid Transaction ID");
        }
    }

    @FXML
    private void handleAccountsNav() {
        loadScene("Accounts.fxml", accountsBtn);
    }

    @FXML
    private void handleMenuNav() {
        loadScene("BankApp.fxml", menuBtn);
    }

    private void loadScene(String fxmlFile, Node sourceButton) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlFile));
            Scene scene = new Scene(loader.load());
            Stage stage = (Stage) sourceButton.getScene().getWindow();
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            lbl13.setText("Navigation failed: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Helper method to refresh accounts table if AccountsController is active
    private void refreshAccountsTable() {
        try {
            AccountDAO tempDao = new AccountDAO(HelloApplication.DB);
            tempDao.getAllAccounts();
        } catch (SQLException e) {
            // Ignore - accounts will refresh when viewed
        }
    }
}