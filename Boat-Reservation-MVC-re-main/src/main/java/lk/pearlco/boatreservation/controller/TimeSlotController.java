package lk.pearlco.boatreservation.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import lk.pearlco.boatreservation.App;
import lk.pearlco.boatreservation.bo.BOFactory;
import lk.pearlco.boatreservation.bo.custom.TimeSlotBO;
import lk.pearlco.boatreservation.dto.TimeSlotDto;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;

public class TimeSlotController {

    @FXML private TextField txtSlotId, txtStartTime, txtEndTime, txtStatus;
    @FXML private DatePicker dateSlot;
    @FXML private Button btnSave;
    @FXML private TableView<TimeSlotDto> tblTimeSlots;
    @FXML private TableColumn<TimeSlotDto, String> colId, colStatus;
    @FXML private TableColumn<TimeSlotDto, LocalDate> colDate;
    @FXML private TableColumn<TimeSlotDto, LocalTime> colStart, colEnd;
    @FXML private TableColumn<TimeSlotDto, Button> colAction;

    private final TimeSlotBO timeSlotBO = (TimeSlotBO) BOFactory.getBoFactory().getBO(BOFactory.BOTypes.TIME_SLOT);
    private ObservableList<TimeSlotDto> slotList = FXCollections.observableArrayList();

    public void initialize() {
        setCellValueFactory();
        loadTable();
        loadNextId();

        tblTimeSlots.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) loadDataToForm(newVal);
        });
    }

    private void loadNextId() {
        try {
            txtSlotId.setText(timeSlotBO.getNextTimeSlotId());
            dateSlot.setValue(LocalDate.now());
            txtStatus.setText("Active");
            btnSave.setText("SAVE RECORD");
        } catch (Exception e) { e.printStackTrace(); }
    }

    private void loadTable() {
        try {
            slotList.clear();
            slotList.addAll(timeSlotBO.getAllTimeSlots());
            tblTimeSlots.setItems(slotList);
        } catch (Exception e) { e.printStackTrace(); }
    }

    private void setCellValueFactory() {
        colId.setCellValueFactory(new PropertyValueFactory<>("slotId"));
        colDate.setCellValueFactory(new PropertyValueFactory<>("slotDate"));
        colStart.setCellValueFactory(new PropertyValueFactory<>("startTime"));
        colEnd.setCellValueFactory(new PropertyValueFactory<>("endTime"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));

        colAction.setCellFactory(param -> new TableCell<>() {
            private final Button btn = new Button();
            @Override
            protected void updateItem(Button item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) { setGraphic(null); }
                else {
                    TimeSlotDto dto = getTableView().getItems().get(getIndex());
                    btn.setText("Blocked".equalsIgnoreCase(dto.getStatus()) ? "Unblock" : "Block");
                    btn.getStyleClass().add("Blocked".equalsIgnoreCase(dto.getStatus()) ? "btn-unblock" : "btn-block");
                    btn.setOnAction(e -> handleStatusToggle(dto));
                    setGraphic(btn);
                }
            }
        });
    }

    private void handleStatusToggle(TimeSlotDto dto) {
        String newStatus = "Blocked".equalsIgnoreCase(dto.getStatus()) ? "Active" : "Blocked";
        try {
            if (timeSlotBO.updateStatus(dto.getSlotId(), newStatus)) {
                new Alert(Alert.AlertType.INFORMATION, "Status Updated!").show();
                loadTable();
            }
        } catch (Exception e) { e.printStackTrace(); }
    }

    @FXML
    void btnSaveOnAction(ActionEvent event) {
        try {
            TimeSlotDto dto = new TimeSlotDto(
                    txtSlotId.getText(), dateSlot.getValue(),
                    LocalTime.parse(txtStartTime.getText()),
                    LocalTime.parse(txtEndTime.getText()), txtStatus.getText()
            );

            boolean success = btnSave.getText().equals("SAVE RECORD") ?
                    timeSlotBO.saveTimeSlot(dto) : timeSlotBO.updateTimeSlot(dto);

            if (success) {
                new Alert(Alert.AlertType.INFORMATION, "Success!").show();
                clearFields();
                loadTable();
                loadNextId();
            }
        } catch (DateTimeParseException e) {
            new Alert(Alert.AlertType.ERROR, "Invalid Time (HH:MM)").show();
        } catch (Exception e) { e.printStackTrace(); }
    }

    private void loadDataToForm(TimeSlotDto dto) {
        txtSlotId.setText(dto.getSlotId());
        dateSlot.setValue(dto.getSlotDate());
        txtStartTime.setText(dto.getStartTime().toString());
        txtEndTime.setText(dto.getEndTime().toString());
        txtStatus.setText(dto.getStatus());
        btnSave.setText("UPDATE RECORD");
    }

    @FXML
    void btnClearOnAction(ActionEvent event) { clearFields(); loadNextId(); }

    private void clearFields() {
        txtStartTime.clear(); txtEndTime.clear(); txtStatus.setText("Active");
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