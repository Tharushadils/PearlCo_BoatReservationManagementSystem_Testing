package lk.pearlco.boatreservation.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import lk.pearlco.boatreservation.App;
import lk.pearlco.boatreservation.bo.BOFactory;
import lk.pearlco.boatreservation.bo.custom.ItemBO;
import lk.pearlco.boatreservation.bo.custom.PurchaseOrderBO;
import lk.pearlco.boatreservation.controller.context.BillContext;
import lk.pearlco.boatreservation.dto.OrderDetailDto;
import lk.pearlco.boatreservation.dto.OrderDto;
import lk.pearlco.boatreservation.dto.StockDto;
import lk.pearlco.boatreservation.view.tdm.CartTM;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class OrderController {

    @FXML private TextField txtPurchaseId, txtCustomerId, txtItemId, txtQty, txtUnitCost;
    @FXML private DatePicker datePurchase;

    @FXML private TableView<StockDto> tblPurchases;
    @FXML private TableColumn<StockDto, String> colPurchaseId, colItem;
    @FXML private TableColumn<StockDto, Integer> colQty;
    @FXML private TableColumn<StockDto, Double> colTotal;

    @FXML private TableView<CartTM> tblOrders;
    @FXML private TableColumn<CartTM, String> colOrderId, colOrderDate;
    @FXML private TableColumn<CartTM, Integer> colOrderItem;
    @FXML private TableColumn<CartTM, Double> colOrderQty, colOrderTotal;

    private final PurchaseOrderBO purchaseOrderBO = (PurchaseOrderBO) BOFactory.getBoFactory().getBO(BOFactory.BOTypes.PURCHASE_ORDER);
    private final ItemBO itemBO = (ItemBO) BOFactory.getBoFactory().getBO(BOFactory.BOTypes.ITEM);

    private ObservableList<CartTM> cartList = FXCollections.observableArrayList();
    private ObservableList<StockDto> stockList = FXCollections.observableArrayList();

    public void initialize() {
        setCellValueFactories();
        loadNextOrderId();
        loadStockTable();
        tblOrders.setItems(cartList);

        if (BillContext.getInstance().getReservation() != null) {
            txtCustomerId.setText(BillContext.getInstance().getReservation().getCustomerId());
        }

        tblPurchases.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                txtItemId.setText(newVal.getItemId());
                txtUnitCost.setText(String.valueOf(newVal.getUnitPrice()));
            }
        });
    }

    private void setCellValueFactories() {
        colPurchaseId.setCellValueFactory(new PropertyValueFactory<>("itemId"));
        colItem.setCellValueFactory(new PropertyValueFactory<>("itemName"));
        colQty.setCellValueFactory(new PropertyValueFactory<>("qtyOnHandlers"));
        colTotal.setCellValueFactory(new PropertyValueFactory<>("unitPrice"));

        colOrderId.setCellValueFactory(new PropertyValueFactory<>("itemId"));
        colOrderDate.setCellValueFactory(new PropertyValueFactory<>("itemName"));
        colOrderItem.setCellValueFactory(new PropertyValueFactory<>("qty"));
        colOrderQty.setCellValueFactory(new PropertyValueFactory<>("unitPrice"));
        colOrderTotal.setCellValueFactory(new PropertyValueFactory<>("total"));
    }

    private void loadStockTable() {
        try {
            stockList.clear();
            stockList.addAll(itemBO.getAllItems());
            tblPurchases.setItems(stockList);
        } catch (Exception e) { e.printStackTrace(); }
    }

    private void loadNextOrderId() {
        try {
            txtPurchaseId.setText(purchaseOrderBO.getNextOrderId());
            datePurchase.setValue(LocalDate.now());
        } catch (Exception e) { e.printStackTrace(); }
    }

    @FXML
    void btnAddToCartOnAction(ActionEvent event) {
        try {
            String id = txtItemId.getText();
            int qty = Integer.parseInt(txtQty.getText());
            double unitPrice = Double.parseDouble(txtUnitCost.getText());
            double total = qty * unitPrice;

            for (CartTM tm : cartList) {
                if (tm.getItemId().equals(id)) {
                    tm.setQty(tm.getQty() + qty);
                    tm.setTotal(tm.getQty() * tm.getUnitPrice());
                    tblOrders.refresh();
                    return;
                }
            }
            cartList.add(new CartTM(id, "Souvenir Item", qty, unitPrice, total));
        } catch (NumberFormatException e) {
            new Alert(Alert.AlertType.ERROR, "Please enter valid quantity and price").show();
        }
    }

    @FXML
    void btnPlaceOrderOnAction(ActionEvent event) {
        if (txtCustomerId.getText().isEmpty() || cartList.isEmpty()) {
            new Alert(Alert.AlertType.ERROR, "Cart is empty!").show();
            return;
        }

        List<OrderDetailDto> details = new ArrayList<>();
        double cartTotal = 0;

        for (CartTM tm : cartList) {
            details.add(new OrderDetailDto(txtPurchaseId.getText(), tm.getItemId(), tm.getItemName(), tm.getQty(), tm.getUnitPrice(), tm.getTotal()));
            cartTotal += tm.getTotal();
        }

        OrderDto orderDto = new OrderDto(txtPurchaseId.getText(), datePurchase.getValue(), txtCustomerId.getText(), details);

        try {
            if (purchaseOrderBO.placeOrder(orderDto)) {

                BillContext context = BillContext.getInstance();
                context.setOrders(details);


                double boatPrice = context.getReservation() != null ? context.getReservation().getBoatPrice() : 0;
                context.setTotal(boatPrice + cartTotal);

                new Alert(Alert.AlertType.INFORMATION, "Order Success! Proceeding to Bill.").showAndWait();

                App.setRoot("Billing");
            }
        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }
    }

    @FXML void btnClearOnAction(ActionEvent event) { cartList.clear(); }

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