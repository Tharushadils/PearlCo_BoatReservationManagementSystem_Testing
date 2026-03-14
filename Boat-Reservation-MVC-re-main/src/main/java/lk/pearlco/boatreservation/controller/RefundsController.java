package lk.pearlco.boatreservation.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import lk.pearlco.boatreservation.App;
import lk.pearlco.boatreservation.bo.BOFactory;
import lk.pearlco.boatreservation.bo.custom.RefundBO;
import lk.pearlco.boatreservation.dto.PaymentDto;

public class RefundsController {

    @FXML private TextField txtSearchPayId;
    @FXML private TableView<PaymentDto> tblRefunds;
    @FXML private TableColumn<PaymentDto, String> colPayId;
    @FXML private TableColumn<PaymentDto, String> colResId;
    @FXML private TableColumn<PaymentDto, Double> colAmount;
    @FXML private TableColumn<PaymentDto, String> colPayDate;
    @FXML private TableColumn<PaymentDto, String> colRefundDate;
    @FXML private TableColumn<PaymentDto, String> colStatus;
    @FXML private TableColumn<PaymentDto, Void> colAction;

    private final RefundBO refundBO = (RefundBO) BOFactory.getBoFactory().getBO(BOFactory.BOTypes.REFUND);
    private final ObservableList<PaymentDto> refundList = FXCollections.observableArrayList();

    public void initialize() {
        setCellValueFactory();
        loadRefundHistory();
    }

    private void setCellValueFactory() {
        colPayId.setCellValueFactory(new PropertyValueFactory<>("payId"));
        colResId.setCellValueFactory(new PropertyValueFactory<>("resId"));
        colAmount.setCellValueFactory(new PropertyValueFactory<>("amount"));
        colPayDate.setCellValueFactory(new PropertyValueFactory<>("payDate"));
        colRefundDate.setCellValueFactory(new PropertyValueFactory<>("refundDate"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));

        colAction.setCellFactory(param -> new TableCell<>() {
            private final Button btnView = new Button("View");

            {
                btnView.setStyle("-fx-background-color: #64748b; -fx-text-fill: white; -fx-cursor: hand;");
                btnView.setOnAction(event -> {
                    PaymentDto selected = getTableView().getItems().get(getIndex());
                    if (selected != null) {
                        String date = selected.getRefundDate() != null ? selected.getRefundDate().toString() : "Not Refunded";
                        new Alert(Alert.AlertType.INFORMATION,
                                "Payment: " + selected.getPayId() + "\nStatus: " + selected.getStatus() + "\nDate: " + date
                        ).show();
                    }
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) setGraphic(null);
                else setGraphic(btnView);
            }
        });
    }

    private void loadRefundHistory() {
        try {
            refundList.clear();
            refundList.addAll(refundBO.getRefundedPayments());
            tblRefunds.setItems(refundList);
        } catch (Exception e) { e.printStackTrace(); }
    }

    @FXML
    void btnSearchOnAction(ActionEvent event) {
        String payId = txtSearchPayId.getText();
        if (payId.isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Please enter a Payment ID").show();
            return;
        }

        try {
            PaymentDto payment = refundBO.getPaymentById(payId);
            if (payment == null) {
                new Alert(Alert.AlertType.ERROR, "Payment Record Not Found").show();
            } else if ("Refunded".equalsIgnoreCase(payment.getStatus())) {
                new Alert(Alert.AlertType.INFORMATION, "This payment is already refunded.").show();
            } else {
                confirmRefund(payment);
            }
        } catch (Exception e) { e.printStackTrace(); }
    }

    private void confirmRefund(PaymentDto dto) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Issue refund for Payment ID: " + dto.getPayId() + "?");
        alert.setTitle("Confirm Refund");
        alert.showAndWait().ifPresent(res -> {
            if (res == ButtonType.OK) {
                try {
                    if (refundBO.refundPayment(dto.getPayId())) {
                        new Alert(Alert.AlertType.INFORMATION, "Refund Processed Successfully!").show();
                        loadRefundHistory();
                        txtSearchPayId.clear();
                    }
                } catch (Exception e) {
                    new Alert(Alert.AlertType.ERROR, "Refund Error: " + e.getMessage()).show();
                }
            }
        });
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