package lk.pearlco.boatreservation.controller;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import lk.pearlco.boatreservation.App;
import lk.pearlco.boatreservation.bo.BOFactory;
import lk.pearlco.boatreservation.bo.custom.ReservationBO;
import lk.pearlco.boatreservation.dto.ReservationDto;
import java.time.LocalDate;
import java.util.List;

public class ReservationController {
    @FXML private TextField txtResId;
    @FXML private TextField txtCustomerId;
    @FXML private TextField txtSlotId;
    @FXML private TextField txtStatus;
    @FXML private DatePicker dtpDate;

    @FXML private TableView<ReservationDto> tblReservations;
    @FXML private TableColumn<ReservationDto, String> colId, colCust, colSlot, colStatus;
    @FXML private TableColumn<ReservationDto, LocalDate> colDate;

    private final ReservationBO reservationBO = (ReservationBO) BOFactory.getBoFactory().getBO(BOFactory.BOTypes.RESERVATION);

    public void initialize() {
        setCellValueFactory();
        loadAllReservations();
        generateNextId();
        dtpDate.setValue(LocalDate.now());


        tblReservations.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                populateFields(newValue);
            }
        });
    }

    private void setCellValueFactory() {
        colId.setCellValueFactory(new PropertyValueFactory<>("resId"));
        colCust.setCellValueFactory(new PropertyValueFactory<>("customerId"));
        colSlot.setCellValueFactory(new PropertyValueFactory<>("slotId"));
        colDate.setCellValueFactory(new PropertyValueFactory<>("resDate"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
    }

    private void populateFields(ReservationDto dto) {
        txtResId.setText(dto.getResId());
        txtCustomerId.setText(dto.getCustomerId());
        txtSlotId.setText(dto.getSlotId());
        dtpDate.setValue(dto.getResDate());
        txtStatus.setText(dto.getStatus());
    }

    private void loadAllReservations() {
        try {
            List<ReservationDto> all = reservationBO.getAllReservations();
            tblReservations.setItems(FXCollections.observableArrayList(all));
        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, "Failed to load reservations").show();
        }
    }

    private void generateNextId() {
        try {
            txtResId.setText(reservationBO.getNextReservationId());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void btnProceedToBillOnAction(ActionEvent event) {
        if (txtCustomerId.getText().isEmpty() || txtSlotId.getText().isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Please enter both Customer ID and Slot ID").show();
            return;
        }

        nav("Billing");
    }

    @FXML
    void btnClearOnAction(ActionEvent event) {
        txtCustomerId.clear();
        txtSlotId.clear();
        txtStatus.setText("Pending");
        dtpDate.setValue(LocalDate.now());
        generateNextId();
        tblReservations.getSelectionModel().clearSelection();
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