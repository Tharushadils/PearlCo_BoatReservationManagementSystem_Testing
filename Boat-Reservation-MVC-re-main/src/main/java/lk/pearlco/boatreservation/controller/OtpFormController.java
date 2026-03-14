package lk.pearlco.boatreservation.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import lk.pearlco.boatreservation.App;
import lk.pearlco.boatreservation.bo.BOFactory;
import lk.pearlco.boatreservation.bo.custom.UserBO;

public class OtpFormController {

    @FXML
    private TextField txtOtp;

    @FXML
    private Button btnVerify;

    private final UserBO userBO = (UserBO) BOFactory.getBoFactory().getBO(BOFactory.BOTypes.USER);

    @FXML
    void btnVerifyOnAction(ActionEvent event) {
        try {
            String inputOtp = txtOtp.getText().trim();


            if (lk.pearlco.boatreservation.bo.custom.impl.UserBOImpl.generatedOtp != null &&
                    lk.pearlco.boatreservation.bo.custom.impl.UserBOImpl.generatedOtp.equals(inputOtp)) {

                showAlert(Alert.AlertType.INFORMATION, "Success", "Verified", "Login Successful! Welcome.");


                App.setRoot("Dasboard");

            } else {

                showAlert(Alert.AlertType.ERROR, "Error", "Verification Failed", "The OTP you entered is incorrect.");
            }

        } catch (Exception e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "Error", "System Error", "An unexpected error occurred.");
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