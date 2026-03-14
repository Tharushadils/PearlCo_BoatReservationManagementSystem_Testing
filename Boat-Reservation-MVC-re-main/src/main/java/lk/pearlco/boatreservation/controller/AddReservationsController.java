package lk.pearlco.boatreservation.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import lk.pearlco.boatreservation.App;
import lk.pearlco.boatreservation.bo.BOFactory;
import lk.pearlco.boatreservation.bo.custom.CustomerBO;
import lk.pearlco.boatreservation.bo.custom.ReservationBO;
import lk.pearlco.boatreservation.controller.context.BillContext;
import lk.pearlco.boatreservation.dto.CustomerDto;
import lk.pearlco.boatreservation.dto.ReservationDto;
import lk.pearlco.boatreservation.session.ReservationSession;
import java.time.LocalDate;

public class AddReservationsController {

    @FXML private TextField txtCustId, txtName, txtEmail, txtPhone, txtAddress, txtResId, txtSlotId, txtStatus;
    @FXML private DatePicker dateRes;

    private final ReservationBO reservationBO = (ReservationBO) BOFactory.getBoFactory().getBO(BOFactory.BOTypes.RESERVATION);
    private final CustomerBO customerBO = (CustomerBO) BOFactory.getBoFactory().getBO(BOFactory.BOTypes.CUSTOMER);

    private boolean isNewCustomer = false;

    @FXML
    public void initialize() {
        loadNextResId();
        txtStatus.setText("Pending");

        dateRes.setValue(ReservationSession.departureDate != null ? ReservationSession.departureDate : LocalDate.now());
        if (ReservationSession.selectedSlot != null) {
            txtSlotId.setText(ReservationSession.selectedSlot.getSlotId());
        }
        toggleCustomerFields(false);
    }

    @FXML
    void btnSearchOnAction(ActionEvent event) {
        try {
            CustomerDto dto = customerBO.searchCustomer(txtCustId.getText());
            if (dto != null) {
                txtName.setText(dto.getName());
                txtEmail.setText(dto.getEmail());
                txtPhone.setText(dto.getPhone());
                txtAddress.setText(dto.getAddress());
                isNewCustomer = false;
                toggleCustomerFields(false);
            } else {
                isNewCustomer = true;
                toggleCustomerFields(true);
                new Alert(Alert.AlertType.INFORMATION, "New Customer detected. Please enter details.").show();
            }
        } catch (Exception e) { e.printStackTrace(); }
    }

    @FXML
    void btnSaveOnAction(ActionEvent event) {
        try {

            if (isNewCustomer) {
                customerBO.saveCustomer(new CustomerDto(txtCustId.getText(), txtName.getText(), txtEmail.getText(), txtPhone.getText(), txtAddress.getText()));
            }


            ReservationDto resDto = new ReservationDto(
                    txtResId.getText(),
                    txtCustId.getText(),
                    txtSlotId.getText(),
                    dateRes.getValue(),
                    txtStatus.getText(),
                    5000.00
            );


            if (reservationBO.saveReservation(resDto)) {
                BillContext.getInstance().setReservation(resDto);

                new Alert(Alert.AlertType.INFORMATION, "Reservation Saved! Choose your souvenirs.").showAndWait();


                App.setRoot("Souvenirs");
            }
        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }
    }

    private void loadNextResId() {
        try { txtResId.setText(reservationBO.getNextReservationId()); } catch (Exception e) { e.printStackTrace(); }
    }

    private void toggleCustomerFields(boolean enable) {
        txtName.setEditable(enable); txtEmail.setEditable(enable);
        txtPhone.setEditable(enable); txtAddress.setEditable(enable);
    }

    @FXML
    void btnClearOnAction(ActionEvent event) {

        txtCustId.clear();
        txtName.clear();
        txtEmail.clear();
        txtPhone.clear();
        txtAddress.clear();

        isNewCustomer = false;
        toggleCustomerFields(false);
    }

    @FXML
    void btnBackOnAction(ActionEvent event) {

        nav("Availability");
    }

    @FXML private void handleDashboard() { nav("Dasboard"); }
    @FXML private void handleBookNow() { nav("Availability"); }
    @FXML private void handleReservations() { nav("Reservation"); }
    @FXML private void handleCustomers() { nav("Customer"); }
    @FXML private void handlePayments() { nav("Payments"); }
    @FXML private void handleRefunds() { nav("Refunds"); }
    @FXML private void handleTimeSlots() { nav("TimeSlot"); }
    @FXML private void handleSouvenirs(){ new Alert(Alert.AlertType.INFORMATION, "Coming Soon").show(); }
    @FXML private void handleStocks() { nav("Stock"); }
    @FXML private void handleReports() { new Alert(Alert.AlertType.INFORMATION, "Coming Soon").show(); }
    @FXML private void handleSettings() { new Alert(Alert.AlertType.INFORMATION, "Coming Soon").show(); }
    @FXML private void handleLogout() { nav("Login"); }

    private void nav(String loc) {
        try { App.setRoot(loc); } catch (Exception e) { e.printStackTrace(); }
    }
}