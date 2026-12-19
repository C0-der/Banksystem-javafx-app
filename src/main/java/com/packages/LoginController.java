package tsiupackages.bankmanagementsystem;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import java.io.IOException;

public class LoginController {

    @FXML private TextField usernameField;
    @FXML private PasswordField PasswordField;
    @FXML private Button loginBtn;
    @FXML private Label lbl4;

    @FXML
    private void initialize() {
        lbl4.setText("Status: Ready");
        loginBtn.setOnAction(event -> handleLogin());
    }

    private void handleLogin() {
        String username = usernameField.getText().trim();
        String password = PasswordField.getText().trim();

        if (username.equals("admin") && password.equals("admin123")) {
            lbl4.setText("Status: Login successful!");
            showAlert(Alert.AlertType.INFORMATION, "Login Successful", "Welcome, " + username + "!");
            loadMainDashboard(username);
        } else if (username.isEmpty() || password.isEmpty()) {
            lbl4.setText("Status: Please enter credentials.");
            showAlert(Alert.AlertType.WARNING, "Missing Information", "Please enter both username and password.");
        } else {
            lbl4.setText("Status: Invalid credentials.");
            showAlert(Alert.AlertType.ERROR, "Login Failed", "Incorrect username or password.");
        }
    }

    private void loadMainDashboard(String username) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("BankApp.fxml"));
            Scene scene = new Scene(loader.load());

            MainController mainController = loader.getController();
            mainController.setUsername(username);

            Stage stage = (Stage) loginBtn.getScene().getWindow();
            stage.setScene(scene);
            stage.setTitle("Bank Management System - Dashboard");
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "Error", "Unable to load dashboard.");
        }
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}