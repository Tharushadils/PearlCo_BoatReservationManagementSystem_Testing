package lk.pearlco.boatreservation.dto;

import java.time.LocalDate;

public class ReservationDto {
    private String resId;
    private String customerId;
    private String customerName;
    private String slotId;
    private String slotDisplay;
    private LocalDate resDate;
    private String status;
    private double boatPrice;

    public ReservationDto() {}


    public ReservationDto(String resId, String customerId, String slotId, LocalDate resDate, String status, double boatPrice) {
        this.resId = resId;
        this.customerId = customerId;
        this.slotId = slotId;
        this.resDate = resDate;
        this.status = status;
        this.boatPrice = boatPrice;
    }


    public ReservationDto(String resId, String customerId, String slotId, LocalDate resDate, String status) {
        this.resId = resId;
        this.customerId = customerId;
        this.slotId = slotId;
        this.resDate = resDate;
        this.status = status;
        this.boatPrice = 0.0;
    }



    public String getResId() { return resId; }
    public void setResId(String resId) { this.resId = resId; }

    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public String getSlotId() { return slotId; }
    public void setSlotId(String slotId) { this.slotId = slotId; }

    public String getSlotDisplay() { return slotDisplay; }
    public void setSlotDisplay(String slotDisplay) { this.slotDisplay = slotDisplay; }

    public LocalDate getResDate() { return resDate; }
    public void setResDate(LocalDate resDate) { this.resDate = resDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public double getBoatPrice() { return boatPrice; }
    public void setBoatPrice(double boatPrice) { this.boatPrice = boatPrice; }
}