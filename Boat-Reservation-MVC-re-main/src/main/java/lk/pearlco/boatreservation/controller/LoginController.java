package lk.pearlco.boatreservation.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import lk.pearlco.boatreservation.App;
import lk.pearlco.boatreservation.bo.BOFactory;
import lk.pearlco.boatreservation.bo.custom.UserBO;
import lk.pearlco.boatreservation.dto.UserDto;

public class LoginController {

    @FXML private TextField txtUsername;
    @FXML private PasswordField txtPassword;
    @FXML private Button btnAccess;


    private final UserBO userBO = (UserBO) BOFactory.getBoFactory().getBO(BOFactory.BOTypes.USER);

    @FXML
    void btnAccessOnAction(ActionEvent event) {
        String username = txtUsername.getText();
        String password = txtPassword.getText();

        if (username.isEmpty() || password.isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Input Error", null, "Please enter both username and password.");
            return;
        }

        try {
            UserDto authenticatedUser = userBO.authenticateUser(username, password);

            if (authenticatedUser != null) {
                showAlert(Alert.AlertType.INFORMATION, "Success", "OTP Sent",
                        "An OTP has been sent to " + authenticatedUser.getEmail() + ".");


                App.setRoot("Otp");
            } else {
                showAlert(Alert.AlertType.ERROR, "Login Failed", null, "Invalid username or password.");
            }

        } catch (Exception e) {
            showAlert(Alert.AlertType.ERROR, "System Error", "Database Error", e.getMessage());
        }
    }

    private void showAlert(Alert.AlertType type, String title, String header, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(header);
        alert.setContentText(content);
        alert.showAndWait();
    }
}