package lk.pearlco.boatreservation.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.text.Text;
import lk.pearlco.boatreservation.App;
import lk.pearlco.boatreservation.bo.BOFactory;
import lk.pearlco.boatreservation.bo.custom.DashboardBO;
import lk.pearlco.boatreservation.dto.LiveScheduleDto;

import java.time.LocalDate;
import java.util.Map;

public class DasboardController {


    @FXML private Text txtTotalCustomers;
    @FXML private Text txtTotalRevenue;
    @FXML private Text txtTotalBookings;


    @FXML private LineChart<String, Number> reservationChart;
    @FXML private TableView<LiveScheduleDto> liveScheduleTable;
    @FXML private TableColumn<LiveScheduleDto, LocalDate> colDate;
    @FXML private TableColumn<LiveScheduleDto, String> colTime;
    @FXML private TableColumn<LiveScheduleDto, Integer> colPax;

    private final DashboardBO dashboardBO = (DashboardBO) BOFactory.getBoFactory().getBO(BOFactory.BOTypes.DASHBOARD);

    public void initialize() {

        colDate.setCellValueFactory(new PropertyValueFactory<>("date"));
        colTime.setCellValueFactory(new PropertyValueFactory<>("timeSlot"));



        loadDashboardStats();
    }

    private void loadDashboardStats() {
        try {

            txtTotalCustomers.setText(String.valueOf(dashboardBO.getCustomerCount()));
            txtTotalBookings.setText(String.valueOf(dashboardBO.getReservationCount()));
            txtTotalRevenue.setText("LKR " + String.format("%.2f", dashboardBO.getTodayIncome()));
            ObservableList<LiveScheduleDto> scheduleList = FXCollections.observableArrayList(dashboardBO.getLiveSchedule());
            liveScheduleTable.setItems(scheduleList);


            XYChart.Series<String, Number> series = new XYChart.Series<>();
            series.setName("Reservations");

            Map<String, Integer> trends = dashboardBO.getReservationTrends();
            for (Map.Entry<String, Integer> entry : trends.entrySet()) {
                series.getData().add(new XYChart.Data<>(entry.getKey(), entry.getValue()));
            }

            reservationChart.getData().clear();
            reservationChart.getData().add(series);

        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Failed to load dashboard data: " + e.getMessage()).show();
        }
    }

    private void nav(String loc) {
        try { App.setRoot(loc); } catch (Exception e) { e.printStackTrace(); }
    }

    @FXML private void handleDashboard() { nav("Dashboard"); }
    @FXML private void handleBookNow() { nav("Availability"); }
    @FXML private void handleReservations() { nav("Reservation"); }
    @FXML private void handleCustomers() { nav("Customer"); }
    @FXML private void handlePayments() { nav("Payments"); }
    @FXML private void handleRefunds() { nav("Refunds"); }
    @FXML private void handleTimeSlots() { nav("TimeSlot"); }
    @FXML private void handleStocks() { nav("Stock"); }
    @FXML private void handleLogout() { nav("Login"); }

    @FXML private void handleSouvenirs() { showComingSoon(); }
    @FXML private void handleReports() { showComingSoon(); }
    @FXML private void handleSettings() { showComingSoon(); }

    private void showComingSoon() {
        new Alert(Alert.AlertType.INFORMATION, "This feature is coming soon!").show();
    }
}