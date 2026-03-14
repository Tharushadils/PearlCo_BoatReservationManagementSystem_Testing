package lk.pearlco.boatreservation.controller;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import lk.pearlco.boatreservation.App;
import lk.pearlco.boatreservation.controller.context.BillContext;
import lk.pearlco.boatreservation.dto.OrderDetailDto;
import lk.pearlco.boatreservation.dto.ReservationDto;

public class BillViewController {
    @FXML private Label lblResId;
    @FXML private Label lblCustId;
    @FXML private Label lblTotal;
    @FXML private TableView<OrderDetailDto> tblBillItems;
    @FXML private TableColumn<OrderDetailDto, String> colItem;
    @FXML private TableColumn<OrderDetailDto, Integer> colQty;
    @FXML private TableColumn<OrderDetailDto, Double> colPrice;

    public void initialize() {

        colItem.setCellValueFactory(new PropertyValueFactory<>("itemId"));
        colQty.setCellValueFactory(new PropertyValueFactory<>("qty"));
        colPrice.setCellValueFactory(new PropertyValueFactory<>("unitPrice"));


        BillContext context = BillContext.getInstance();
        ReservationDto res = context.getReservation();

        if (res != null) {
            lblResId.setText(res.getResId());
            lblCustId.setText(res.getCustomerId());
            lblTotal.setText(String.format("Rs. %.2f", context.getTotal()));

            // Populate the summary table
            tblBillItems.setItems(FXCollections.observableArrayList(context.getOrders()));
        }
    }

    @FXML
    void btnConfirmPaymentOnAction() {
        // This is where you would call BO to save to DB
        new Alert(Alert.AlertType.INFORMATION, "Payment Confirmed!").show();
        try {
            App.setRoot("Dashboard");
        } catch (Exception e) { e.printStackTrace(); }
    }


    // --- Navigation ---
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