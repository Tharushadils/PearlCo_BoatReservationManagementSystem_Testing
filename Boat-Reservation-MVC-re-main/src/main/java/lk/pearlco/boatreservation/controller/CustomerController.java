package lk.pearlco.boatreservation.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.KeyEvent;
import lk.pearlco.boatreservation.App;
import lk.pearlco.boatreservation.bo.BOFactory;
import lk.pearlco.boatreservation.bo.custom.CustomerBO;
import lk.pearlco.boatreservation.dto.CustomerDto;
import lk.pearlco.boatreservation.view.tdm.CustomerTM;
import java.util.List;

public class CustomerController {
    @FXML private TableView<CustomerTM> tblCustomers;
    @FXML private TableColumn<CustomerTM, String> colId, colName, colEmail, colPhone, colAddress;
    @FXML private TextField txtCustId, txtName, txtEmail, txtPhone, txtAddress, txtSearch;
    @FXML private Button btnSave;

    private final CustomerBO customerBO = (CustomerBO) BOFactory.getBoFactory().getBO(BOFactory.BOTypes.CUSTOMER);


    private final ObservableList<CustomerTM> masterData = FXCollections.observableArrayList();

    public void initialize() {
        setCellValueFactory();
        loadAllCustomers();
        generateNextId();

        tblCustomers.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                setDataToTextFields(newValue);
                btnSave.setText("UPDATE RECORD");
            }
        });
    }

    private void setCellValueFactory() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colPhone.setCellValueFactory(new PropertyValueFactory<>("phone"));
        colAddress.setCellValueFactory(new PropertyValueFactory<>("address"));
    }

    private void loadAllCustomers() {
        try {
            masterData.clear();
            List<CustomerDto> allCustomers = customerBO.getAllCustomers();
            for (CustomerDto dto : allCustomers) {
                masterData.add(new CustomerTM(dto.getCustomerId(), dto.getName(), dto.getEmail(), dto.getPhone(), dto.getAddress()));
            }
            tblCustomers.setItems(masterData);
        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, "Error loading customers: " + e.getMessage()).show();
        }
    }

    @FXML
    void txtSearchOnKeyReleased(KeyEvent event) {
        String filter = txtSearch.getText().toLowerCase();
        FilteredList<CustomerTM> filteredData = new FilteredList<>(masterData, p -> true);

        filteredData.setPredicate(customer -> {
            if (filter == null || filter.isEmpty()) return true;

            if (customer.getName().toLowerCase().contains(filter)) return true;
            if (customer.getId().toLowerCase().contains(filter)) return true;
            return false;
        });


        SortedList<CustomerTM> sortedData = new SortedList<>(filteredData);
        sortedData.comparatorProperty().bind(tblCustomers.comparatorProperty());
        tblCustomers.setItems(sortedData);
    }

    @FXML
    void btnSaveOnAction(ActionEvent event) {
        if (txtName.getText().isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Name cannot be empty!").show();
            return;
        }

        CustomerDto dto = new CustomerDto(txtCustId.getText(), txtName.getText(), txtEmail.getText(), txtPhone.getText(), txtAddress.getText());
        try {
            boolean isSuccess;
            if (btnSave.getText().equalsIgnoreCase("UPDATE RECORD")) {
                isSuccess = customerBO.updateCustomer(dto);
                if (isSuccess) new Alert(Alert.AlertType.INFORMATION, "Customer Updated!").show();
            } else {
                isSuccess = customerBO.saveCustomer(dto);
                if (isSuccess) new Alert(Alert.AlertType.INFORMATION, "Customer Saved!").show();
            }
            loadAllCustomers();
            clearFields();
        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }
    }

    @FXML
    void btnClearOnAction(ActionEvent event) { clearFields(); }

    private void clearFields() {
        txtCustId.clear(); txtName.clear(); txtEmail.clear(); txtPhone.clear(); txtAddress.clear(); txtSearch.clear();
        btnSave.setText("SAVE CUSTOMER");
        generateNextId();
        loadAllCustomers();
    }

    private void generateNextId() {
        try { txtCustId.setText(customerBO.getNextCustomerId()); } catch (Exception e) { e.printStackTrace(); }
    }

    private void setDataToTextFields(CustomerTM tm) {
        txtCustId.setText(tm.getId());
        txtName.setText(tm.getName());
        txtEmail.setText(tm.getEmail());
        txtPhone.setText(tm.getPhone());
        txtAddress.setText(tm.getAddress());
    }

    @FXML private void handleDashboard() { nav("Dasboard"); }
    @FXML private void handleBookNow() { nav("Availability"); }
    @FXML private void handleReservations() { nav("Reservation"); }
    @FXML private void handleCustomers() { nav("Customer"); }
    @FXML private void handlePayments() { nav("Payments"); }
    @FXML private void handleRefunds() { nav("Refunds"); }
    @FXML private void handleTimeSlots() { nav("TimeSlot"); }
    @FXML private void handleSouvenirs() { nav("Souvenirs"); }
    @FXML private void handleStocks() { nav("Stock"); }
    @FXML private void handleReports() { nav("Report"); }
    @FXML private void handleSettings() { nav("Settings"); }
    @FXML private void handleLogout() { nav("Login"); }

    private void nav(String loc) {
        try { App.setRoot(loc); } catch (Exception e) { e.printStackTrace(); }
    }
}