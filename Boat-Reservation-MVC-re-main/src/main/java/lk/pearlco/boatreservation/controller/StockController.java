package lk.pearlco.boatreservation.controller;

import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import lk.pearlco.boatreservation.App;
import lk.pearlco.boatreservation.bo.BOFactory;
import lk.pearlco.boatreservation.bo.custom.ItemBO;
import lk.pearlco.boatreservation.dto.StockDto;
import lk.pearlco.boatreservation.view.tdm.StockTM;
import java.util.List;

public class StockController {
    @FXML private TableView<StockTM> tblSouvenirs;
    @FXML private TableColumn<StockTM, String> colId, colName, colCategory, colStatus;
    @FXML private TableColumn<StockTM, Double> colPrice;
    @FXML private TableColumn<StockTM, Integer> colQty;
    @FXML private TextField txtSouvenirId, txtName, txtCategory, txtPrice, txtQty;
    @FXML private Button btnSave;

    ItemBO itemBO = (ItemBO) BOFactory.getBoFactory().getBO(BOFactory.BOTypes.ITEM);

    public void initialize() {
        setCellValueFactory();
        loadAllItems();
        generateNextId();


        tblSouvenirs.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                txtSouvenirId.setText(newVal.getItemId());
                txtName.setText(newVal.getItemName());
                txtCategory.setText(newVal.getCategory());
                txtPrice.setText(String.valueOf(newVal.getUnitPrice()));
                txtQty.setText(String.valueOf(newVal.getQtyOnHandlers()));
                btnSave.setText("UPDATE RECORD");
            }
        });
    }

    private void setCellValueFactory() {
        colId.setCellValueFactory(new PropertyValueFactory<>("itemId"));
        colName.setCellValueFactory(new PropertyValueFactory<>("itemName"));
        colCategory.setCellValueFactory(new PropertyValueFactory<>("category"));
        colPrice.setCellValueFactory(new PropertyValueFactory<>("unitPrice"));
        colQty.setCellValueFactory(new PropertyValueFactory<>("qtyOnHandlers"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
    }

    @FXML
    void btnSaveOnAction(ActionEvent event) {
        try {

            if (txtName.getText().isEmpty() || txtPrice.getText().isEmpty() || txtQty.getText().isEmpty()) {
                new Alert(Alert.AlertType.WARNING, "Please fill all fields!").show();
                return;
            }

            StockDto dto = new StockDto(
                    txtSouvenirId.getText(),
                    txtName.getText(),
                    txtCategory.getText(),
                    Double.parseDouble(txtPrice.getText()),
                    Integer.parseInt(txtQty.getText()),
                    "Available"
            );

            boolean isDone = btnSave.getText().equals("UPDATE RECORD") ? itemBO.updateItem(dto) : itemBO.saveItem(dto);

            if (isDone) {
                new Alert(Alert.AlertType.INFORMATION, "Inventory Updated successfully!").show();
                loadAllItems();
                clearFields();
            }
        } catch (NumberFormatException e) {
            new Alert(Alert.AlertType.ERROR, "Price and Qty must be numeric!").show();
        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }
    }

//    private void loadAllItems() {
//        ObservableList<StockTM> obList = FXCollections.observableArrayList();
//        try {
//            List<StockDto> allItems = itemBO.getAllItems();
//            for (StockDto d : allItems) {
//                obList.add(new StockTM(d.getItemId(), d.getItemName(), d.getCategory(), d.getUnitPrice(), d.getQtyOnHandlers(), d.getStatus()));
//            }
//            tblSouvenirs.setItems(obList);
//        } catch (Exception e) { e.printStackTrace(); }
//    }

    private void loadAllItems() {
        try {
            List<StockDto> allItems = itemBO.getAllItems();

            ObservableList<StockTM> obList = FXCollections.observableArrayList();

            for (StockDto d : allItems) {
                obList.add(new StockTM(
                        d.getItemId(),
                        d.getItemName(),
                        d.getCategory(),
                        d.getUnitPrice(),
                        d.getQtyOnHandlers(),
                        d.getStatus()
                ));
            }


            Platform.runLater(() -> {
                tblSouvenirs.setItems(obList);
                tblSouvenirs.refresh();
            });

        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Error loading items: " + e.getMessage()).show();
        }
    }

    private void generateNextId() {
        try { txtSouvenirId.setText(itemBO.getNextItemId()); } catch (Exception e) { e.printStackTrace(); }
    }

    @FXML
    void btnClearOnAction(ActionEvent event) {
        clearFields();
    }

    private void clearFields() {
        txtSouvenirId.clear();
        txtName.clear();
        txtCategory.clear();
        txtPrice.clear();
        txtQty.clear();
        btnSave.setText("SAVE RECORD");
        generateNextId();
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