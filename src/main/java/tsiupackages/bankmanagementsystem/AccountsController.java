package tsiupackages.bankmanagementsystem;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.fxml.FXMLLoader;
import java.io.IOException;
import java.sql.SQLException;

public class AccountsController {
    private final AccountDAO dao;

    @FXML private TableView<Account> accountsTable;
    @FXML private TableColumn<Account, String> account_idColumn;
    @FXML private TableColumn<Account, String> accountownerColumn;
    @FXML private TableColumn<Account, Double> balanceColumn;
    @FXML private Label lbl3, lbl2;
    @FXML private Button addBtn, updateBtn, deleteBtn, transactionBtn, menuBtn;

    public AccountsController() {
        this.dao = new AccountDAO(HelloApplication.DB);
    }

    @FXML
    public void initialize() {
        account_idColumn.setCellValueFactory(cell -> cell.getValue().account_idProperty());
        accountownerColumn.setCellValueFactory(cell -> cell.getValue().accountOwnerProperty());
        balanceColumn.setCellValueFactory(cell -> cell.getValue().balanceProperty().asObject());
        loadAccounts();
    }

    private void loadAccounts() {
        try {
            ObservableList<Account> data = FXCollections.observableArrayList(dao.getAllAccounts());
            accountsTable.setItems(data);
            lbl2.setText("Total Accounts: " + data.size());
        } catch (SQLException e) {
            lbl3.setText("Error loading accounts: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @FXML
    private void handleAdd() {
        Dialog<ButtonType> dialog = new Dialog<>();
        dialog.setTitle("Add New Account");
        dialog.setHeaderText("Create a New Bank Account");

        // Create form fields
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20, 20, 20, 20));

        TextField ownerField = new TextField();
        ownerField.setPromptText("Account Owner Name");
        TextField balanceField = new TextField();
        balanceField.setPromptText("Initial Balance");

        grid.add(new Label("Account Owner:"), 0, 0);
        grid.add(ownerField, 1, 0);
        grid.add(new Label("Initial Balance:"), 0, 1);
        grid.add(balanceField, 1, 1);

        dialog.getDialogPane().setContent(grid);
        dialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

        dialog.setResultConverter(buttonType -> {
            if (buttonType == ButtonType.OK) {
                return buttonType;
            }
            return null;
        });

        dialog.showAndWait().ifPresent(response -> {
            try {
                String owner = ownerField.getText().trim();
                String balanceText = balanceField.getText().trim();

                if (owner.isEmpty()) {
                    throw new IllegalArgumentException("Owner name cannot be empty");
                }
                if (balanceText.isEmpty()) {
                    throw new IllegalArgumentException("Balance cannot be empty");
                }

                double balance = Double.parseDouble(balanceText);
                if (balance < 0) {
                    throw new IllegalArgumentException("Balance cannot be negative");
                }

                dao.addAccount(null, owner, balance);
                lbl3.setText("Account added successfully");
                loadAccounts();
            } catch (NumberFormatException e) {
                lbl3.setText("Add failed: Invalid balance amount");
            } catch (Exception e) {
                lbl3.setText("Add failed: " + e.getMessage());
                e.printStackTrace();
            }
        });
    }

    @FXML
    private void handleUpdate() {
        Account selected = accountsTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            lbl3.setText("Select an account to update");
            return;
        }

        TextInputDialog dialog = new TextInputDialog(selected.getAccountOwner());
        dialog.setHeaderText("Update Account Owner");
        dialog.setContentText("Enter new owner name:");
        dialog.showAndWait().ifPresent(newOwner -> {
            if (newOwner == null || newOwner.trim().isEmpty()) {
                lbl3.setText("Owner name cannot be empty");
                return;
            }

            try {
                HelloApplication.DB.openConnection();
                String sql = "UPDATE Accounts SET accountOwner = ? WHERE account_id = ?";
                HelloApplication.DB.setPstmt(sql);
                HelloApplication.DB.getPstmt().setString(1, newOwner.trim());
                HelloApplication.DB.getPstmt().setInt(2, Integer.parseInt(selected.getAccount_id()));
                int rowsUpdated = HelloApplication.DB.getPstmt().executeUpdate();
                HelloApplication.DB.closeConnection();

                if (rowsUpdated > 0) {
                    lbl3.setText("Account updated successfully");
                    loadAccounts();
                } else {
                    lbl3.setText("Update failed: Account not found");
                }
            } catch (SQLException e) {
                lbl3.setText("Update failed: " + e.getMessage());
                e.printStackTrace();
            }
        });
    }

    @FXML
    private void handleDelete() {
        Account selected = accountsTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            lbl3.setText("Select an account to delete");
            return;
        }

        Alert confirmAlert = new Alert(Alert.AlertType.CONFIRMATION);
        confirmAlert.setTitle("Confirm Delete");
        confirmAlert.setHeaderText("Delete Account");
        confirmAlert.setContentText("Are you sure you want to delete account: " + selected.getAccount_id() + "?");

        confirmAlert.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                try {
                    HelloApplication.DB.openConnection();
                    String sql = "DELETE FROM Accounts WHERE account_id = ?";
                    HelloApplication.DB.setPstmt(sql);
                    HelloApplication.DB.getPstmt().setInt(1, Integer.parseInt(selected.getAccount_id()));
                    int rowsDeleted = HelloApplication.DB.getPstmt().executeUpdate();
                    HelloApplication.DB.closeConnection();

                    if (rowsDeleted > 0) {
                        lbl3.setText("Account deleted successfully");
                        loadAccounts();
                    } else {
                        lbl3.setText("Delete failed: Account not found");
                    }
                } catch (SQLException e) {
                    lbl3.setText("Delete failed: " + e.getMessage());
                    e.printStackTrace();
                }
            }
        });
    }

    @FXML
    private void handleTransactionsNav() {
        loadScene("Transactions.fxml", transactionBtn);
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
            lbl3.setText("Navigation failed: " + e.getMessage());
            e.printStackTrace();
        }
    }
}