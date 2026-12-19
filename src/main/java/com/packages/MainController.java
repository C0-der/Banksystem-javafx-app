package tsiupackages.bankmanagementsystem;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import java.io.IOException;

public class MainController {

    @FXML private Button accountBtn;
    @FXML private Button transactionsBtn;
    @FXML private Button managemyaccountsBtn;
    @FXML private Button viewtransactionsBtn;
    @FXML private Button logoutBtn;
    @FXML private Label lbl7;

    @FXML
    private void initialize() {
        accountBtn.setOnAction(event -> loadScene("Accounts.fxml", "Accounts"));
        managemyaccountsBtn.setOnAction(event -> loadScene("Accounts.fxml", "Accounts"));
        transactionsBtn.setOnAction(event -> loadScene("Transactions.fxml", "Transactions"));
        viewtransactionsBtn.setOnAction(event -> loadScene("Transactions.fxml", "Transactions"));
        logoutBtn.setOnAction(event -> loadScene("Login.fxml", "Login"));
    }

    public void setUsername(String username) {
        lbl7.setText("Welcome,\n" + username);
    }

    private void loadScene(String fxmlFile, String title) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlFile));
            Scene scene = new Scene(loader.load());

            Stage stage = (Stage) accountBtn.getScene().getWindow();
            stage.setScene(scene);
            stage.setTitle("Bank Management System - " + title);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}