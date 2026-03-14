package lk.pearlco.boatreservation.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import lk.pearlco.boatreservation.App;
import lk.pearlco.boatreservation.bo.custom.PaymentBO;
import lk.pearlco.boatreservation.bo.custom.impl.PaymentBOImpl;
import lk.pearlco.boatreservation.controller.context.BillContext;
import lk.pearlco.boatreservation.dto.BillItemDto;
import lk.pearlco.boatreservation.dto.OrderDetailDto;
import lk.pearlco.boatreservation.dto.ReservationDto;

import java.net.URL;
import java.util.ResourceBundle;

public class BillingController implements Initializable {

    @FXML private TableView<BillItemDto> tblBillItems;
    @FXML private TableColumn<BillItemDto, String> colDescription;
    @FXML private TableColumn<BillItemDto, Integer> colQty;
    @FXML private TableColumn<BillItemDto, Double> colPrice;
    @FXML private Label lblGrandTotal;
    @FXML
    private TextField txtPaymentId;

    private final ObservableList<BillItemDto> billList = FXCollections.observableArrayList();
    PaymentBO paymentBO = new PaymentBOImpl();

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        colDescription.setCellValueFactory(new PropertyValueFactory<>("description"));
        colQty.setCellValueFactory(new PropertyValueFactory<>("qty"));
        colPrice.setCellValueFactory(new PropertyValueFactory<>("price"));

        loadBillData();
    }

    private void loadBillData() {
        billList.clear();


        BillContext context = BillContext.getInstance();
        ReservationDto reservation = context.getReservation();


        if (reservation != null) {
            billList.add(new BillItemDto(
                    "Boat Trip Reservation (" + reservation.getSlotId() + ")",
                    1,
                    reservation.getBoatPrice()
            ));
        }


        if (context.getOrders() != null) {
            for (OrderDetailDto order : context.getOrders()) {
                billList.add(new BillItemDto(
                        "Souvenir Item: " + order.getItemId(),
                        order.getQty(),
                        order.getUnitPrice()
                ));
            }
        }

        tblBillItems.setItems(billList);

        lblGrandTotal.setText(String.format("LKR %.2f", context.getTotal()));
    }

    @FXML
    void btnGenerateBillOnAction() {
        new Alert(Alert.AlertType.INFORMATION, "Bill Generated Successfully!").show();

        nav("Dasboard");
    }


    @FXML
    void handlePrint(ActionEvent event) {
        String payId = txtPaymentId.getText();

        if (payId == null || payId.isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Please select a payment first!").show();
            return;
        }

        try {
            paymentBO.generatePaymentReceipt(payId);
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Reporting Error: " + e.getMessage()).show();
        }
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