package lk.pearlco.boatreservation.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import lk.pearlco.boatreservation.App;
import lk.pearlco.boatreservation.bo.BOFactory;
import lk.pearlco.boatreservation.bo.custom.PaymentBO;
import lk.pearlco.boatreservation.dto.PaymentDto;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class PaymentsController {

    @FXML private TextField txtPayId;
    @FXML private TextField txtResId;
    @FXML private TextField txtAmount;
    @FXML private ComboBox<String> cmbMethod;
    @FXML private DatePicker datePay;
    @FXML private Button btnSave;

    @FXML private TableView<PaymentDto> tblPayments;
    @FXML private TableColumn<PaymentDto, String> colId;
    @FXML private TableColumn<PaymentDto, String> colRes;
    @FXML private TableColumn<PaymentDto, Number> colAmount;
    @FXML private TableColumn<PaymentDto, String> colMethod;
    @FXML private TableColumn<PaymentDto, LocalDate> colDate;
    @FXML private TableColumn<PaymentDto, String> colStatus;
    @FXML private TableColumn<PaymentDto, Button> colAction;

    private final PaymentBO paymentBO = (PaymentBO) BOFactory.getBoFactory().getBO(BOFactory.BOTypes.PAYMENT);
    private final ObservableList<PaymentDto> paymentList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        loadNextId();
        loadPaymentMethods();
        setCellValueFactories();
        loadTable();

        tblPayments.getSelectionModel().selectedItemProperty().addListener((obs, old, selected) -> {
            if (selected != null) {
                fillFields(selected);
            }
        });
    }

    @FXML
    void btnClearOnAction(ActionEvent event) {
        clearFields();
        loadNextId();
    }

    private void loadNextId() {
        try {
            txtPayId.setText(paymentBO.getNextPaymentId());
            datePay.setValue(LocalDate.now());
        } catch (Exception e) {
            showError("Failed to load next ID: " + e.getMessage());
        }
    }

    private void loadPaymentMethods() {
        cmbMethod.getItems().addAll("Cash", "Card", "Bank Transfer");
        cmbMethod.getSelectionModel().selectFirst();
    }

    private void setCellValueFactories() {
        colId.setCellValueFactory(new PropertyValueFactory<>("payId"));
        colRes.setCellValueFactory(new PropertyValueFactory<>("resId"));
        colAmount.setCellValueFactory(new PropertyValueFactory<>("amount"));
        colMethod.setCellValueFactory(new PropertyValueFactory<>("paymentMethod"));
        colDate.setCellValueFactory(new PropertyValueFactory<>("payDate"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));

        colDate.setCellFactory(col -> new TableCell<>() {
            private final DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd");

            @Override
            protected void updateItem(LocalDate date, boolean empty) {
                super.updateItem(date, empty);
                setText(empty || date == null ? "" : date.format(fmt));
            }
        });


        colAction.setCellFactory(param -> new TableCell<>() {
            private final Button btn = new Button("Refund");

            {
                btn.setStyle("-fx-background-color: #f59e0b; -fx-text-fill: white;");
                btn.setOnAction(e -> {
                    PaymentDto row = getTableView().getItems().get(getIndex());
                    refundPayment(row.getPayId());
                });
            }

            @Override
            protected void updateItem(Button item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || getTableRow() == null) {
                    setGraphic(null);
                    return;
                }

                PaymentDto dto = getTableRow().getItem();
                if ("Refunded".equals(dto.getStatus())) {
                    btn.setText("Refunded");
                    btn.setDisable(true);
                    btn.setStyle("-fx-background-color: #94a3b8; -fx-text-fill: white;");
                } else {
                    btn.setText("Refund");
                    btn.setDisable(false);
                    btn.setStyle("-fx-background-color: #f59e0b; -fx-text-fill: white;");
                }
                setGraphic(btn);
            }
        });
    }

    @FXML
    void btnSaveOnAction(ActionEvent event) {
        try {
            if (txtResId.getText().trim().isEmpty()) {
                showWarning("Reservation ID is required!");
                return;
            }
            if (txtAmount.getText().trim().isEmpty()) {
                showWarning("Amount is required!");
                return;
            }

            double amount = Double.parseDouble(txtAmount.getText().trim());

            PaymentDto dto = new PaymentDto(
                    txtPayId.getText().trim(),
                    txtResId.getText().trim(),
                    amount,
                    datePay.getValue(),
                    cmbMethod.getValue(),
                    "Paid"
            );

            if (paymentBO.savePayment(dto)) {
                new Alert(Alert.AlertType.INFORMATION, "Payment saved successfully!").show();
                clearFields();
                loadNextId();
                loadTable();
            }
        } catch (NumberFormatException e) {
            showError("Invalid amount format!");
        } catch (Exception e) {
            showError(e.getMessage());
        }
    }

    @FXML
    void handlePrint(ActionEvent event) {
        String payId = txtPayId.getText().trim();
        if (payId.isEmpty()) {
            showWarning("Please select or enter a Payment ID to print!");
            return;
        }

        try {
            paymentBO.generatePaymentReceipt(payId);
        } catch (Exception e) {
            showError("Failed to generate receipt:\n" + e.getMessage());
        }
    }

    private void refundPayment(String payId) {
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION,
                "Process refund for payment " + payId + "?", ButtonType.YES, ButtonType.NO);
        confirm.showAndWait().ifPresent(response -> {
            if (response == ButtonType.YES) {
                try {
                    String refundId = paymentBO.processRefund(payId);
                    if (refundId != null) {
                        new Alert(Alert.AlertType.INFORMATION, "Refund processed. Refund ID: " + refundId).show();
                        loadTable();
                    }
                } catch (Exception e) {
                    showError("Refund failed: " + e.getMessage());
                }
            }
        });
    }

    private void loadTable() {
        try {
            paymentList.setAll(paymentBO.getAllPayments());
            tblPayments.setItems(paymentList);
        } catch (Exception e) {
            showError("Failed to load payments: " + e.getMessage());
        }
    }

    private void fillFields(PaymentDto dto) {
        txtPayId.setText(dto.getPayId());
        txtResId.setText(dto.getResId());
        txtAmount.setText(String.format("%.2f", dto.getAmount()));
        datePay.setValue(dto.getPayDate());
        cmbMethod.setValue(dto.getPaymentMethod());
    }

    private void clearFields() {
        txtResId.clear();
        txtAmount.clear();
        datePay.setValue(LocalDate.now());
        cmbMethod.getSelectionModel().selectFirst();
    }


    private void showError(String msg) {
        new Alert(Alert.AlertType.ERROR, msg).show();
    }

    private void showWarning(String msg) {
        new Alert(Alert.AlertType.WARNING, msg).show();
    }

    @FXML private void handleDashboard() { nav("Dasboard"); }
    @FXML private void handleBookNow()    { nav("Availability"); }
    @FXML private void handleReservations(){ nav("Reservation"); }
    @FXML private void handleCustomers()  { nav("Customer"); }
    @FXML private void handlePayments()   { nav("Payments"); }
    @FXML private void handleRefunds()    { nav("Refunds"); }
    @FXML private void handleTimeSlots()  { nav("TimeSlot"); }
    @FXML private void handleSouvenirs()  { new Alert(Alert.AlertType.INFORMATION, "Coming Soon").show(); }
    @FXML private void handleStocks()     { nav("Stock"); }
    @FXML private void handleReports()    { new Alert(Alert.AlertType.INFORMATION, "Coming Soon").show(); }
    @FXML private void handleSettings()   { new Alert(Alert.AlertType.INFORMATION, "Coming Soon").show(); }
    @FXML private void handleLogout()     { nav("Login"); }

    private void nav(String viewName) {
        try {
            App.setRoot(viewName);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}