package lk.pearlco.boatreservation.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import lk.pearlco.boatreservation.App;
import lk.pearlco.boatreservation.bo.BOFactory;
import lk.pearlco.boatreservation.bo.custom.AvailabilityBO;
import lk.pearlco.boatreservation.bo.custom.TimeSlotBO;
import lk.pearlco.boatreservation.dto.CheckAvailabilityDto;
import lk.pearlco.boatreservation.dto.TimeSlotDto;



import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import lk.pearlco.boatreservation.session.ReservationSession;
import static lk.pearlco.boatreservation.session.ReservationSession.selectedSlot;

public class AvailabilityController {

    @FXML private DatePicker dateDeparture;
    @FXML private ComboBox<String> cmbPassengers;
    @FXML private ComboBox<TimeSlotDto> cmbSlot;

    @FXML private Label lblResultTitle;
    @FXML private Label lblResultDesc;
    @FXML private Button btnProceed;

    private final TimeSlotBO timeSlotBO = (TimeSlotBO) BOFactory.getBoFactory().getBO(BOFactory.BOTypes.TIME_SLOT);
    private final AvailabilityBO availabilityBO = (AvailabilityBO) BOFactory.getBoFactory().getBO(BOFactory.BOTypes.AVAILABILITY);

    @FXML
    public void initialize() {
        loadPassengerCount();
        loadTimeSlots();
        resetStatus();
    }

    private void loadPassengerCount() {
        for (int i = 1; i <= 20; i++) {
            cmbPassengers.getItems().add(String.valueOf(i));
        }
        cmbPassengers.getSelectionModel().selectFirst();
    }

    private void loadTimeSlots() {
        try {

            ArrayList<TimeSlotDto> allActiveSlots = availabilityBO.getAllTimeSlots();


            cmbSlot.getItems().clear();
            cmbSlot.getItems().addAll(allActiveSlots);
            System.out.println("Controller: Loading " + allActiveSlots.size() + " slots into ComboBox");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void btnScanOnAction(ActionEvent event) {
        LocalDate date = dateDeparture.getValue();
        TimeSlotDto selected = cmbSlot.getValue();

        if (date == null || selected == null) {
            new Alert(Alert.AlertType.WARNING, "Select Date and Slot!").show();
            return;
        }

        try {

            boolean isAvailable = timeSlotBO.checkAvailability(selected.getSlotId(), date);

            if (isAvailable) {
                lblResultTitle.setText("AVAILABLE");
                lblResultTitle.setStyle("-fx-text-fill: green;");
                btnProceed.setVisible(true);

            } else {
                lblResultTitle.setText("BOOKED");
                lblResultTitle.setStyle("-fx-text-fill: red;");
                btnProceed.setVisible(false);
            }
        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }
    }

    @FXML
    void btnProceedOnAction(ActionEvent event) {
       ReservationSession.departureDate = dateDeparture.getValue();
       ReservationSession.selectedSlot = cmbSlot.getValue(); 
        try {
            App.setRoot("AddReservations");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void resetStatus() {
        lblResultTitle.setText("SYSTEM READY");
        lblResultTitle.setStyle("-fx-text-fill: #334155; -fx-font-size: 24px; -fx-font-weight: 800;");
        lblResultDesc.setText("Enter details to query maritime database.");
        lblResultDesc.setStyle("-fx-text-fill: #64748b;");
        btnProceed.setVisible(false);
    }

    

    @FXML private void handleDashboard() { nav("Dasboard"); }
    @FXML private void handleBookNow() { nav("Availability"); }
    @FXML private void handleReservations() { nav("Reservation"); }
    @FXML private void handleCustomers() { nav("Customer"); }
    @FXML private void handlePayments() { nav("Payments"); }
    @FXML private void handleRefunds() { nav("Refunds"); }
    @FXML private void handleTimeSlots() { nav("TimeSlot"); }
    @FXML private void handleSouvenirs() { new Alert(Alert.AlertType.INFORMATION, "Coming Soon").show(); }
    @FXML private void handleStocks() { nav("Stock"); }
    @FXML private void handleReports() { new Alert(Alert.AlertType.INFORMATION, "Coming Soon").show(); }
    @FXML private void handleSettings() { new Alert(Alert.AlertType.INFORMATION, "Coming Soon").show(); }
    @FXML private void handleLogout() { nav("Login"); }
  

    private void nav(String loc) {
        try { App.setRoot(loc); } catch (Exception e) { e.printStackTrace(); }
    }
}